import sbt.*

object Dependencies {

  object Evo {
    val MetricTools = "com.evolutiongaming" %% "metric-tools" % "3.0.2"
    val CatsHelper = "com.evolutiongaming" %% "cats-helper" % "3.13.2"
    val SCache = "com.evolution" %% "scache" % "6.0.2"
    val ExecutorTools = "com.evolutiongaming" %% "executor-tools" % "1.0.5"
    val SMetrics = "com.evolutiongaming" %% "smetrics" % "3.1.0"
    val ScalaTools = "com.evolutiongaming" %% "scala-tools" % "3.0.6"
    val ConfigTools = "com.evolutiongaming" %% "config-tools" % "1.0.5"
    val FutureHelper = "com.evolutiongaming" %% "future-helper" % "1.0.7"
    val SequentiallyPekko = "com.evolutiongaming" %% "sequentially-pekko" % "3.2.0"
    val SStream = "com.evolutiongaming" %% "sstream" % "1.3.0"
    val Retry = "com.evolutiongaming" %% "retry" % "3.1.0"
  }

  object Pekko {
    private val version = "1.7.1"
    val Actor = "org.apache.pekko" %% "pekko-actor" % version
    val Cluster = "org.apache.pekko" %% "pekko-cluster" % version
    val ClusterTyped = "org.apache.pekko" %% "pekko-cluster-typed" % version
    val ClusterTools = "org.apache.pekko" %% "pekko-cluster-tools" % version
    val Testkit = "org.apache.pekko" %% "pekko-testkit" % version
    val Stream = "org.apache.pekko" %% "pekko-stream" % version
    val Slf4j = "org.apache.pekko" %% "pekko-slf4j" % version
    val DistributedData = "org.apache.pekko" %% "pekko-distributed-data" % version
    val ClusterSharding = "org.apache.pekko" %% "pekko-cluster-sharding" % version
    val Persistence = "org.apache.pekko" %% "pekko-persistence" % version
    val PersistenceQuery = "org.apache.pekko" %% "pekko-persistence-query" % version
    val PersistenceTestkit = "org.apache.pekko" %% "pekko-persistence-testkit" % version
    val Remote = "org.apache.pekko" %% "pekko-remote" % version
    val Protobuf = "org.apache.pekko" %% "pekko-protobuf-v3" % version

    // needed for testing Pekko modules version mismatch logic
    val OlderSlf4j = "org.apache.pekko" %% "pekko-slf4j" % "1.2.1" // scala-steward:off
  }

  object PekkoHttp {
    private val version = "1.5.0"
    val Core = "org.apache.pekko" %% "pekko-http-core" % version
    val Testkit = "org.apache.pekko" %% "pekko-http-testkit" % version

    // needed for testing Pekko-Http modules version mismatch logic
    val OlderTestkit = "org.apache.pekko" %% "pekko-http-testkit" % "1.2.0" // scala-steward:off
  }

  object Cats {
    val Core = "org.typelevel" %% "cats-core" % "2.13.0"
    val Effect = "org.typelevel" %% "cats-effect" % "3.7.1"
  }

  object Scodec {
    val Bits = "org.scodec" %% "scodec-bits" % "1.2.5"
    // see https://github.com/scodec/scodec/issues/365
    object Scala2 {
      val Core = "org.scodec" %% "scodec-core" % "1.11.11" // the last scodec-core version built for 2.13
    }
    object Scala3 {
      val Core = "org.scodec" %% "scodec-core" % "2.3.3"
    }
  }

  object Misc {
    val Logging = "com.typesafe.scala-logging" %% "scala-logging" % "3.9.6"
    val KindProjector = "org.typelevel" % "kind-projector" % "0.13.4"
  }

  object Pureconfig {
    private val version = "0.17.12"
    val Pureconfig = "com.github.pureconfig" %% "pureconfig" % version
    object Scala3 {
      val Core = "com.github.pureconfig" %% "pureconfig-core" % version
      val Generic = "com.github.pureconfig" %% "pureconfig-generic-scala3" % version
    }
  }

  object Prometheus {
    // fixing the prometheus version in place because we use a 0.9.0 fork internally
    private val version = "0.9.0" // scala-steward:off
    val simpleclient = "io.prometheus" % "simpleclient" % version
  }

  object PrometheusV1 {
    private val version = "1.10.0"
    val MetricsCore = "io.prometheus" % "prometheus-metrics-core" % version
  }

  object Dropwizard {
    val MetricsGraphite = "io.dropwizard.metrics" % "metrics-graphite" % "4.2.40"
  }

  object RabbitMq {
    val AmqpClient = "com.rabbitmq" % "amqp-client" % "5.39.0"
  }

  object Logback {
    private val version = "1.6.10"
    val Core = "ch.qos.logback" % "logback-core" % version
    val Classic = "ch.qos.logback" % "logback-classic" % version
  }

  object Slf4j {
    private val version = "2.0.20"
    val Api = "org.slf4j" % "slf4j-api" % version
    val Log4jOverSlf4j = "org.slf4j" % "log4j-over-slf4j" % version
  }

  object TestLib {
    val ScalaTest = "org.scalatest" %% "scalatest" % "3.2.20"
  }
}
