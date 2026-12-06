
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
import org.jetbrains.annotations.Nullable;

/**
 * A comment on a cost. Comments are formatted using [Markdown](https://www.markdownguide.org/)
 * and users should be aware that HTML embedding is not permitted due to the risk of cross-site
 * attacks and other embedding challenges.
 */
public class ProjectCostCommentDto
{
    private @NotNull String id;
    private @NotNull String text;
    private @NotNull String authorId;
    private @Nullable String authorName;
    private @NotNull String createDate;
    private @NotNull String modifyDate;
    private @NotNull DiscussionEmoji[] emoji;

    /**
     * Primary constructor
     */
    public ProjectCostCommentDto() {
    }

    /**
     * The unique identifier of the comment.
     *
     * @return The field id
     */
    public @NotNull String getId() { return this.id; }
    /**
     * The unique identifier of the comment.
     *
     * @param value The new value for id
     */
    public void setId(@NotNull String value) { this.id = value; }
    /**
     * The text of the comment, in Markdown format.
     *
     * @return The field text
     */
    public @NotNull String getText() { return this.text; }
    /**
     * The text of the comment, in Markdown format.
     *
     * @param value The new value for text
     */
    public void setText(@NotNull String value) { this.text = value; }
    /**
     * The unique identifier of the user who wrote the comment.
     *
     * @return The field authorId
     */
    public @NotNull String getAuthorId() { return this.authorId; }
    /**
     * The unique identifier of the user who wrote the comment.
     *
     * @param value The new value for authorId
     */
    public void setAuthorId(@NotNull String value) { this.authorId = value; }
    /**
     * The name of the user who wrote the comment, or null if they are no longer in the workspace.
     *
     * @return The field authorName
     */
    public @Nullable String getAuthorName() { return this.authorName; }
    /**
     * The name of the user who wrote the comment, or null if they are no longer in the workspace.
     *
     * @param value The new value for authorName
     */
    public void setAuthorName(@Nullable String value) { this.authorName = value; }
    /**
     * When the comment was written.
     *
     * @return The field createDate
     */
    public @NotNull String getCreateDate() { return this.createDate; }
    /**
     * When the comment was written.
     *
     * @param value The new value for createDate
     */
    public void setCreateDate(@NotNull String value) { this.createDate = value; }
    /**
     * When the comment's text was last changed; the same as the create date if it never has been.
     * Emoji reactions don't change it.
     *
     * @return The field modifyDate
     */
    public @NotNull String getModifyDate() { return this.modifyDate; }
    /**
     * When the comment's text was last changed; the same as the create date if it never has been.
     * Emoji reactions don't change it.
     *
     * @param value The new value for modifyDate
     */
    public void setModifyDate(@NotNull String value) { this.modifyDate = value; }
    /**
     * The emoji reactions to the comment, each with the users who reacted with it. Empty if there
     * are none.
     *
     * @return The field emoji
     */
    public @NotNull DiscussionEmoji[] getEmoji() { return this.emoji; }
    /**
     * The emoji reactions to the comment, each with the users who reacted with it. Empty if there
     * are none.
     *
     * @param value The new value for emoji
     */
    public void setEmoji(@NotNull DiscussionEmoji[] value) { this.emoji = value; }
};
