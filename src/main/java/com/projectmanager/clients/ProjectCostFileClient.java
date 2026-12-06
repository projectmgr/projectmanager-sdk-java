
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
import com.projectmanager.models.ProjectCostFileDto;


/**
 * Contains all methods related to ProjectCostFile
 */
public class ProjectCostFileClient
{
    private ProjectManagerClient client;

    /**
     * Constructor for the ProjectCostFile API collection
     *
     * @param client A {@link com.projectmanager.ProjectManagerClient} platform client
     */
    public ProjectCostFileClient(@NotNull ProjectManagerClient client) {
        super();
        this.client = client;
    }

    /**
     * Retrieve the files attached to a cost, oldest first. Files that have been deleted, or that
     * failed the virus scan, are left out. A closed Project's cost files can still be retrieved.
     *
     * @param projectCostId The unique identifier of the cost
     * @return A {@link com.projectmanager.AstroResult} containing the results
     */
    public @NotNull AstroResult<ProjectCostFileDto[]> retrieveProjectCostFiles(@NotNull String projectCostId)
    {
        RestRequest<ProjectCostFileDto[]> r = new RestRequest<ProjectCostFileDto[]>(this.client, "GET", "/api/data/project-costs/{projectCostId}/files");
        r.AddPath("{projectCostId}", projectCostId == null ? "" : projectCostId.toString());
        return r.Call(new TypeToken<AstroResult<ProjectCostFileDto[]>>() {}.getType());
    }

    /**
     * Uploads a file and attaches it to a cost. The file is stored in the Project's default folder.
     *
     * When you upload a File, please allow a few moments for the File to be processed and verified.
     * ProjectManager may reject File uploads that contain problems such as malware. Once a File has
     * completed the upload process, you may retrieve it using the DownloadFile API.
     *
     * @param projectCostId The unique identifier of the cost
     * @param fileName The full path of a file to upload to the API
     * @return A {@link com.projectmanager.AstroResult} containing the results
     */
    public @NotNull AstroResult<ProjectCostFileDto> uploadProjectCostFile(@NotNull String projectCostId, @NotNull byte[] fileName)
    {
        RestRequest<ProjectCostFileDto> r = new RestRequest<ProjectCostFileDto>(this.client, "POST", "/api/data/project-costs/{projectCostId}/files");
        r.AddPath("{projectCostId}", projectCostId == null ? "" : projectCostId.toString());
        return r.Call(new TypeToken<AstroResult<ProjectCostFileDto>>() {}.getType());
    }
}
