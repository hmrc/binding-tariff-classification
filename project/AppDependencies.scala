import sbt.*

object AppDependencies {
  private lazy val mongoHmrcVersion = "2.15.0"
  private lazy val bootstrapVersion = "10.10.0"
  private lazy val pekkoVersion     = "1.7.1"
  private lazy val logbackVersion   = "1.6.8"

  lazy val compile: Seq[ModuleID] = Seq(
    "uk.gov.hmrc"                  %% "bootstrap-backend-play-30"   % bootstrapVersion,
    "uk.gov.hmrc.mongo"            %% "hmrc-mongo-play-30"          % mongoHmrcVersion,
    "org.apache.pekko"             %% "pekko-stream"                % pekkoVersion,
    "org.apache.pekko"             %% "pekko-actor-typed"           % pekkoVersion,
    "org.apache.pekko"             %% "pekko-serialization-jackson" % pekkoVersion,
    "org.typelevel"                %% "cats-core"                   % "2.13.0",
    "com.github.pathikrit"         %% "better-files"                % "3.9.2",
    "org.quartz-scheduler"          % "quartz"                      % "2.5.2",
    "com.fasterxml.jackson.module" %% "jackson-module-scala"        % "2.23.1"
  )

  val test: Seq[ModuleID] = Seq(
    "uk.gov.hmrc"       %% "bootstrap-test-play-30"  % bootstrapVersion,
    "uk.gov.hmrc.mongo" %% "hmrc-mongo-test-play-30" % mongoHmrcVersion,
    "org.apache.pekko"  %% "pekko-http-testkit"      % "1.5.0"
  ).map(_ % Test)

  // Temporary overrides to address CVE-2026-104721.
  // Remove once Play/Bootstrap includes patched Logback dependencies.
  val overrides: Seq[ModuleID] = Seq(
    "ch.qos.logback" % "logback-classic" % logbackVersion,
    "ch.qos.logback" % "logback-core"    % logbackVersion
  )

  def apply(): Seq[ModuleID] = compile ++ test
}
