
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


package com.projectmanager.clients;

import com.projectmanager.ProjectManagerClient;
import com.projectmanager.RestRequest;
import com.projectmanager.BlobRequest;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import com.google.gson.reflect.TypeToken;
import com.projectmanager.AstroResult;
import com.projectmanager.models.ProjectCostCommentDto;

import com.projectmanager.models.ProjectCostCommentCreateDto;
import com.projectmanager.models.ProjectCostCommentUpdateDto;
import com.projectmanager.models.EmojiDto;

/**
 * Contains all methods related to ProjectCostComment
 */
public class ProjectCostCommentClient
{
    private ProjectManagerClient client;

    /**
     * Constructor for the ProjectCostComment API collection
     *
     * @param client A {@link com.projectmanager.ProjectManagerClient} platform client
     */
    public ProjectCostCommentClient(@NotNull ProjectManagerClient client) {
        super();
        this.client = client;
    }

    /**
     * Retrieve every comment written about a cost, oldest first. A closed Project's cost comments
     * can still be retrieved.
     *
     * @param projectCostId The unique identifier of the cost
     * @return A {@link com.projectmanager.AstroResult} containing the results
     */
    public @NotNull AstroResult<ProjectCostCommentDto[]> retrieveProjectCostComments(@NotNull String projectCostId)
    {
        RestRequest<ProjectCostCommentDto[]> r = new RestRequest<ProjectCostCommentDto[]>(this.client, "GET", "/api/data/project-costs/{projectCostId}/comments");
        r.AddPath("{projectCostId}", projectCostId == null ? "" : projectCostId.toString());
        return r.Call(new TypeToken<AstroResult<ProjectCostCommentDto[]>>() {}.getType());
    }

    /**
     * Adds a Markdown-formatted comment to a cost.
     *
     * Comments are formatted using [Markdown](https://www.markdownguide.org/) and users should be
     * aware that HTML embedding is not permitted due to the risk of cross-site attacks and other
     * embedding challenges.
     *
     * @param projectCostId The unique identifier of the cost being commented upon
     * @param body The Markdown-formatted text of the comment
     * @return A {@link com.projectmanager.AstroResult} containing the results
     */
    public @NotNull AstroResult<ProjectCostCommentDto> createProjectCostComment(@NotNull String projectCostId, @NotNull ProjectCostCommentCreateDto body)
    {
        RestRequest<ProjectCostCommentDto> r = new RestRequest<ProjectCostCommentDto>(this.client, "POST", "/api/data/project-costs/{projectCostId}/comments");
        r.AddPath("{projectCostId}", projectCostId == null ? "" : projectCostId.toString());
        if (body != null) { r.AddBody(body); }
        return r.Call(new TypeToken<AstroResult<ProjectCostCommentDto>>() {}.getType());
    }

    /**
     * Replaces the text of a comment on a cost. Only the comment's author can change it.
     *
     * Comments are formatted using [Markdown](https://www.markdownguide.org/) and users should be
     * aware that HTML embedding is not permitted due to the risk of cross-site attacks and other
     * embedding challenges.
     *
     * @param commentId The unique identifier of the comment
     * @param body The new Markdown-formatted text of the comment
     * @return A {@link com.projectmanager.AstroResult} containing the results
     */
    public @NotNull AstroResult<Object> updateProjectCostComment(@NotNull String commentId, @NotNull ProjectCostCommentUpdateDto body)
    {
        RestRequest<Object> r = new RestRequest<Object>(this.client, "PUT", "/api/data/project-costs/comments/{commentId}");
        r.AddPath("{commentId}", commentId == null ? "" : commentId.toString());
        if (body != null) { r.AddBody(body); }
        return r.Call(new TypeToken<AstroResult<Object>>() {}.getType());
    }

    /**
     * Removes a comment from a cost. Only the comment's author can remove it.
     *
     * @param commentId The unique identifier of the comment
     * @return A {@link com.projectmanager.AstroResult} containing the results
     */
    public @NotNull AstroResult<Object> removeProjectCostComment(@NotNull String commentId)
    {
        RestRequest<Object> r = new RestRequest<Object>(this.client, "DELETE", "/api/data/project-costs/comments/{commentId}");
        r.AddPath("{commentId}", commentId == null ? "" : commentId.toString());
        return r.Call(new TypeToken<AstroResult<Object>>() {}.getType());
    }

    /**
     * Adds the user's emoji reaction to a comment on a cost, such as ":thumbsup:" to like it. Adding
     * an emoji the user has already reacted with changes nothing.
     *
     * @param commentId The unique identifier of the comment
     * @param body The shortcode of the emoji, including its colons
     * @return A {@link com.projectmanager.AstroResult} containing the results
     */
    public @NotNull AstroResult<Object> addProjectCostCommentEmoji(@NotNull String commentId, @NotNull EmojiDto body)
    {
        RestRequest<Object> r = new RestRequest<Object>(this.client, "POST", "/api/data/project-costs/comments/{commentId}/emoji");
        r.AddPath("{commentId}", commentId == null ? "" : commentId.toString());
        if (body != null) { r.AddBody(body); }
        return r.Call(new TypeToken<AstroResult<Object>>() {}.getType());
    }

    /**
     * Removes the user's emoji reaction from a comment on a cost. Removing an emoji the user hasn't
     * reacted with changes nothing.
     *
     * @param commentId The unique identifier of the comment
     * @param body The shortcode of the emoji, including its colons
     * @return A {@link com.projectmanager.AstroResult} containing the results
     */
    public @NotNull AstroResult<Object> removeProjectCostCommentEmoji(@NotNull String commentId, @NotNull EmojiDto body)
    {
        RestRequest<Object> r = new RestRequest<Object>(this.client, "DELETE", "/api/data/project-costs/comments/{commentId}/emoji");
        r.AddPath("{commentId}", commentId == null ? "" : commentId.toString());
        if (body != null) { r.AddBody(body); }
        return r.Call(new TypeToken<AstroResult<Object>>() {}.getType());
    }
}
