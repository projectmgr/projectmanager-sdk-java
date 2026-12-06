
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
import com.projectmanager.models.EntityHistoryDto;


/**
 * Contains all methods related to ProjectCostHistory
 */
public class ProjectCostHistoryClient
{
    private ProjectManagerClient client;

    /**
     * Constructor for the ProjectCostHistory API collection
     *
     * @param client A {@link com.projectmanager.ProjectManagerClient} platform client
     */
    public ProjectCostHistoryClient(@NotNull ProjectManagerClient client) {
        super();
        this.client = client;
    }

    /**
     * Retrieve the history of a cost, newest change first. Names are shown as they were when each
     * change was made, so a unit, category, task or person renamed or deleted since still reads as it
     * did. A closed Project's cost history can still be retrieved.
     *
     * @param projectCostId The unique identifier of the cost
     * @return A {@link com.projectmanager.AstroResult} containing the results
     */
    public @NotNull AstroResult<EntityHistoryDto[]> retrieveProjectCostHistory(@NotNull String projectCostId)
    {
        RestRequest<EntityHistoryDto[]> r = new RestRequest<EntityHistoryDto[]>(this.client, "GET", "/api/data/project-costs/{projectCostId}/history");
        r.AddPath("{projectCostId}", projectCostId == null ? "" : projectCostId.toString());
        return r.Call(new TypeToken<AstroResult<EntityHistoryDto[]>>() {}.getType());
    }
}
