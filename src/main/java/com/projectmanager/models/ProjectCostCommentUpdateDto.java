
/**
 * ProjectManager API for Java
 *
 * (c) ProjectManager.com, Inc.
 *
 * For the full copyright and license information, please view the LICENSE
 * file that was distributed with this source code.
 *
 * @author     ProjectManager.com <support@projectmanager.com>
 * @copyright  ProjectManager.com, Inc.
 * @link       https://github.com/projectmgr/projectmanager-sdk-java
 */


package com.projectmanager.models;

import org.jetbrains.annotations.NotNull;

/**
 * The new text of a comment on a cost.
 */
public class ProjectCostCommentUpdateDto
{
    private @NotNull String text;

    /**
     * Primary constructor
     */
    public ProjectCostCommentUpdateDto() {
    }

    /**
     * The text that replaces the comment's, in Markdown format.
     *
     * Comments are formatted using [Markdown](https://www.markdownguide.org/) and users should be
     * aware that HTML embedding is not permitted due to the risk of cross-site attacks and other
     * embedding challenges.
     *
     * @return The field text
     */
    public @NotNull String getText() { return this.text; }
    /**
     * The text that replaces the comment's, in Markdown format.
     *
     * Comments are formatted using [Markdown](https://www.markdownguide.org/) and users should be
     * aware that HTML embedding is not permitted due to the risk of cross-site attacks and other
     * embedding challenges.
     *
     * @param value The new value for text
     */
    public void setText(@NotNull String value) { this.text = value; }
};
