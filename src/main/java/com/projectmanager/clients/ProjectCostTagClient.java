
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
import com.projectmanager.models.ProjectCostTagDto;

import com.projectmanager.models.NameDto;

/**
 * Contains all methods related to ProjectCostTag
 */
public class ProjectCostTagClient
{
    private ProjectManagerClient client;

    /**
     * Constructor for the ProjectCostTag API collection
     *
     * @param client A {@link com.projectmanager.ProjectManagerClient} platform client
     */
    public ProjectCostTagClient(@NotNull ProjectManagerClient client) {
        super();
        this.client = client;
    }

    /**
     * Retrieve the Tags on a cost, by name. A closed Project's cost tags can still be retrieved.
     *
     * @param projectCostId The unique identifier of the cost
     * @return A {@link com.projectmanager.AstroResult} containing the results
     */
    public @NotNull AstroResult<ProjectCostTagDto[]> retrieveProjectCostTags(@NotNull String projectCostId)
    {
        RestRequest<ProjectCostTagDto[]> r = new RestRequest<ProjectCostTagDto[]>(this.client, "GET", "/api/data/project-costs/{projectCostId}/tags");
        r.AddPath("{projectCostId}", projectCostId == null ? "" : projectCostId.toString());
        return r.Call(new TypeToken<AstroResult<ProjectCostTagDto[]>>() {}.getType());
    }

    /**
     * Replaces the Tags on a cost with the Tags named. Names are matched with the workspace's Tags
     * ignoring case, and a name the workspace doesn't have yet becomes a new Tag. An empty list
     * removes every Tag from the cost.
     *
     * @param projectCostId The unique identifier of the cost
     * @param body The names of the Tags the cost should have
     * @return A {@link com.projectmanager.AstroResult} containing the results
     */
    public @NotNull AstroResult<ProjectCostTagDto[]> replaceProjectCostTags(@NotNull String projectCostId, @NotNull NameDto[] body)
    {
        RestRequest<ProjectCostTagDto[]> r = new RestRequest<ProjectCostTagDto[]>(this.client, "POST", "/api/data/project-costs/{projectCostId}/tags");
        r.AddPath("{projectCostId}", projectCostId == null ? "" : projectCostId.toString());
        if (body != null) { r.AddBody(body); }
        return r.Call(new TypeToken<AstroResult<ProjectCostTagDto[]>>() {}.getType());
    }

    /**
     * Adds the Tags named to a cost, keeping the Tags it already has. Names are matched with the
     * workspace's Tags ignoring case, and a name the workspace doesn't have yet becomes a new Tag.
     *
     * @param projectCostId The unique identifier of the cost
     * @param body The names of the Tags to add
     * @return A {@link com.projectmanager.AstroResult} containing the results
     */
    public @NotNull AstroResult<ProjectCostTagDto[]> addProjectCostTags(@NotNull String projectCostId, @NotNull NameDto[] body)
    {
        RestRequest<ProjectCostTagDto[]> r = new RestRequest<ProjectCostTagDto[]>(this.client, "PUT", "/api/data/project-costs/{projectCostId}/tags");
        r.AddPath("{projectCostId}", projectCostId == null ? "" : projectCostId.toString());
        if (body != null) { r.AddBody(body); }
        return r.Call(new TypeToken<AstroResult<ProjectCostTagDto[]>>() {}.getType());
    }

    /**
     * Removes the Tags named from a cost. Names are matched ignoring case, and a name the cost
     * doesn't have is ignored. The Tags themselves stay in the workspace.
     *
     * @param projectCostId The unique identifier of the cost
     * @param body The names of the Tags to remove
     * @return A {@link com.projectmanager.AstroResult} containing the results
     */
    public @NotNull AstroResult<ProjectCostTagDto[]> removeProjectCostTags(@NotNull String projectCostId, @NotNull NameDto[] body)
    {
        RestRequest<ProjectCostTagDto[]> r = new RestRequest<ProjectCostTagDto[]>(this.client, "DELETE", "/api/data/project-costs/{projectCostId}/tags");
        r.AddPath("{projectCostId}", projectCostId == null ? "" : projectCostId.toString());
        if (body != null) { r.AddBody(body); }
        return r.Call(new TypeToken<AstroResult<ProjectCostTagDto[]>>() {}.getType());
    }
}
