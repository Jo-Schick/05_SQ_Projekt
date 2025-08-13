/**
 * RegelwerkTests
 * <p>
 * Autor: Jonas Schick
 * Mitwirkend: Hendrik Wenau
 */

package de.hsos.sq.madn.bdd;

import org.junit.platform.suite.api.ConfigurationParameter;
import org.junit.platform.suite.api.IncludeEngines;
import org.junit.platform.suite.api.Suite;

import static io.cucumber.junit.platform.engine.Constants.*;

@Suite
@IncludeEngines({"cucumber"})
@ConfigurationParameter(key = FEATURES_PROPERTY_NAME, value = "file:src/test/java/de/hsos/sq/madn/bdd/features")
@ConfigurationParameter(key = GLUE_PROPERTY_NAME, value = "de.hsos.sq.madn.bdd.steps")
@ConfigurationParameter(key = PLUGIN_PROPERTY_NAME, value = "pretty, html:target/cucumber-report/cucumber.html")
public class RunCucumberTest {

}
