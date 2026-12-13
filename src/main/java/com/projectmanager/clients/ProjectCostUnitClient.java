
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
import com.projectmanager.models.ProjectCostUnitDetailDto;
import com.projectmanager.models.ProjectCostUnitCreateDto;

import com.projectmanager.models.ProjectCostUnitUpdateDto;

/**
 * Contains all methods related to ProjectCostUnit
 */
public class ProjectCostUnitClient
{
    private ProjectManagerClient client;

    /**
     * Constructor for the ProjectCostUnit API collection
     *
     * @param client A {@link com.projectmanager.ProjectManagerClient} platform client
     */
    public ProjectCostUnitClient(@NotNull ProjectManagerClient client) {
        super();
        this.client = client;
    }

    /**
     * Retrieves every cost unit in the workspace, ordered by name, with whether each is the
     * default, the resource default (Hour) or a system unit (Each and Hour). A workspace is given
     * its initial units the first time they are retrieved.
     *
     * @return A {@link com.projectmanager.AstroResult} containing the results
     */
    public @NotNull AstroResult<ProjectCostUnitDetailDto[]> retrieveProjectCostUnits()
    {
        RestRequest<ProjectCostUnitDetailDto[]> r = new RestRequest<ProjectCostUnitDetailDto[]>(this.client, "GET", "/api/data/project-costs/units");
        return r.Call(new TypeToken<AstroResult<ProjectCostUnitDetailDto[]>>() {}.getType());
    }

    /**
     * Creates a cost unit in the workspace. Only Name is required, and it must not match another
     * unit's name, ignoring case. A new unit isn't the default unless asked to be; making it the
     * default takes the role from the unit that held it.
     *
     * @param body The data used to create the unit
     * @return A {@link com.projectmanager.AstroResult} containing the results
     */
    public @NotNull AstroResult<ProjectCostUnitDetailDto> createProjectCostUnit(@NotNull ProjectCostUnitCreateDto body)
    {
        RestRequest<ProjectCostUnitDetailDto> r = new RestRequest<ProjectCostUnitDetailDto>(this.client, "POST", "/api/data/project-costs/units");
        if (body != null) { r.AddBody(body); }
        return r.Call(new TypeToken<AstroResult<ProjectCostUnitDetailDto>>() {}.getType());
    }

    /**
     * Renames a cost unit, or makes it the default. Only the values sent are changed. Making a
     * unit the default takes the role from the unit that held it; costs keep their units. Each and
     * Hour can't be renamed, but either can be made the default.
     *
     * @param unitId The unique identifier of the unit
     * @param body The values to change
     * @return A {@link com.projectmanager.AstroResult} containing the results
     */
    public @NotNull AstroResult<ProjectCostUnitDetailDto> updateProjectCostUnit(@NotNull String unitId, @NotNull ProjectCostUnitUpdateDto body)
    {
        RestRequest<ProjectCostUnitDetailDto> r = new RestRequest<ProjectCostUnitDetailDto>(this.client, "PUT", "/api/data/project-costs/units/{unitId}");
        r.AddPath("{unitId}", unitId == null ? "" : unitId.toString());
        if (body != null) { r.AddBody(body); }
        return r.Call(new TypeToken<AstroResult<ProjectCostUnitDetailDto>>() {}.getType());
    }

    /**
     * Deletes a cost unit. Every cost in it, on any Project, moves to the default unit. If the
     * unit was the default, the role returns to Each and the costs move there. Each and Hour can't
     * be deleted.
     *
     * @param unitId The unique identifier of the unit
     * @return A {@link com.projectmanager.AstroResult} containing the results
     */
    public @NotNull AstroResult<Object> deleteProjectCostUnit(@NotNull String unitId)
    {
        RestRequest<Object> r = new RestRequest<Object>(this.client, "DELETE", "/api/data/project-costs/units/{unitId}");
        r.AddPath("{unitId}", unitId == null ? "" : unitId.toString());
        return r.Call(new TypeToken<AstroResult<Object>>() {}.getType());
    }
}
