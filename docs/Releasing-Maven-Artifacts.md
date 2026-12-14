## Releasing the Maven Artifacts ##

This guide covers releasing the two Maven artifacts, `groovy-eclipse-compiler` and `groovy-eclipse-batch`, to the Groovy Artifactory (`plugins-release-local`) and to Maven Central. Each release is signed once and staged locally with [Njord](https://github.com/maveniverse/njord). The same staged files are then published to both repositories, so Artifactory and Central hold identical artifacts.

The artifacts are built as before; only staging and publishing are new. The staging files live in `extras/release`.

### One-Time Setup

You need:

* Maven 3.9 or later for staging and publishing. Njord does not load on older versions. Building the artifacts can stay on any Maven version; if `mvn` on your `PATH` is older, pass the newer one to Ant with `-Dmvn.executable=<path to mvn or mvn.cmd>`.
* Ant, already used to build `groovy-eclipse-batch`.
* GnuPG (on Windows, [Gpg4win](https://www.gpg4win.org/)) with a signing key. Maven Central checks signatures against public key servers, so publish the public key once:

  ```
  gpg --full-generate-key
  gpg --keyserver keys.openpgp.org --send-keys <key id>
  ```

* A Central Portal account with publishing rights on the `org.codehaus.groovy` namespace, and a [Portal user token](https://central.sonatype.org/publish/generate-portal-token/).

Add the credentials to `~/.m2/settings.xml`:

```xml
<settings>
  <servers>
    <server>
      <!-- Groovy Artifactory, used by the "deploy" publisher; same id as the root pom.xml -->
      <id>groovy-plugins-release</id>
      <username>ARTIFACTORY_USER</username>
      <password>ARTIFACTORY_API_KEY</password>
    </server>
    <server>
      <!-- Central Portal user token, used by the "sonatype-cp" publisher -->
      <id>sonatype-cp</id>
      <username>PORTAL_TOKEN_USER</username>
      <password>PORTAL_TOKEN_PASSWORD</password>
    </server>
  </servers>
</settings>
```

If the GPG key has a passphrase, the GPG agent prompts for it when signing; to sign without a prompt, set the `MAVEN_GPG_PASSPHRASE` environment variable.

### Stage a Release

Staging signs the artifact, its POM, sources and javadoc, and places them in a local store under `~/.njord`. Nothing is uploaded yet.

**groovy-eclipse-compiler**: set the release version in `extras/groovy-eclipse-compiler/pom.xml` and build it as usual (`mvn package`), then:

```
cd extras/release
ant stage-compiler -Dversion=3.9.2
```

**groovy-eclipse-batch**: instead of `ant install`, run the `stage` target. It builds the artifacts exactly as `package` does, then signs and stages them:

```
cd extras/groovy-eclipse-batch-builder
ant stage
```

### Check the Staged Store

All `mvn njord:...` commands run in `extras/release`, which pins the Njord version.

```
cd extras/release
mvn njord:list
mvn njord:list-content -Dnjord.store=<store>
mvn njord:validate -Dnjord.store=<store> -Dnjord.publisher=sonatype-cp -Dnjord.details
```

`njord:list` shows the stores, named like `groovy-eclipse-release-00001`; each staging run creates a new one. Use that name as `<store>` in the commands on this page. `njord:validate` checks the store against the Maven Central requirements (signatures, checksums, sources, javadoc and POM metadata) without uploading anything.

### Publish to Artifactory

```
mvn njord:publish -Dnjord.store=<store> -Dnjord.publisher=deploy -DaltDeploymentRepository=groovy-plugins-release::https://groovy.jfrog.io/artifactory/plugins-release-local
```

The store is kept after publishing, so the same files can go to Maven Central later.

### Publish to Maven Central

When the release has been tested from Artifactory, publish the same store to the Central Portal:

```
mvn njord:publish -Dnjord.store=<store> -Dnjord.publisher=sonatype-cp
```

Add `-Dnjord.dryRun` first to see what would be uploaded. The upload creates a deployment in the [Central Portal](https://central.sonatype.com/publishing/deployments); unless `-Dnjord.publishingType=AUTOMATIC` is given, press *Publish* there to release it. A release on Maven Central cannot be changed or removed afterwards.

### Clean Up

Once a release is on both repositories, drop its local store:

```
mvn njord:drop -Dnjord.store=<store>
```
