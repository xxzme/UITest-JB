import com.intellij.driver.sdk.ui.components.common.ideFrame
import com.intellij.driver.sdk.ui.components.elements.checkBox
import com.intellij.driver.sdk.ui.components.elements.dialog
import com.intellij.driver.sdk.ui.components.elements.tree
import com.intellij.driver.sdk.ui.xQuery
import com.intellij.driver.sdk.waitForIndicators
import com.intellij.ide.starter.driver.engine.runIdeWithDriver
import com.intellij.ide.starter.ide.IdeProductProvider
import com.intellij.ide.starter.models.TestCase
import com.intellij.ide.starter.project.GitHubProject
import com.intellij.ide.starter.runner.Starter
import org.junit.jupiter.api.Assertions
import org.junit.jupiter.api.Test
import kotlin.time.Duration.Companion.minutes

class UITest {
    @Test
    fun `enable auto create changelists in settings`() {
        Starter.newContext(
            testName = "testChangelists",
            TestCase(
                IdeProductProvider.IC, GitHubProject.fromGithub(
                    branchName = "master",
                    repoRelativeUrl = "yankils/hello-world"
                )
            )
                .withVersion("2025.2"),
        ).runIdeWithDriver().useDriverAndCloseIde {
            waitForIndicators(1.minutes) // waits till the project is opened
            ideFrame {
                openSettingsDialog()

                dialog {
                    val settingsTree = tree(xQuery { byAccessibleName("Settings categories") })

                    settingsTree.clickPath("Version Control", "Changelists")

                    val changelistsCheckBox =
                        checkBox(xQuery { byAccessibleName("Create changelists automatically") })

                    changelistsCheckBox.click()

                    Assertions.assertTrue(changelistsCheckBox.isSelected()) // check if checkbox is selected

                    okButton.click()
                }

            }
        }
    }
}


