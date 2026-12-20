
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
import com.projectmanager.models.ProjectCostCategoryDetailDto;
import com.projectmanager.models.ProjectCostCategoryCreateDto;

import com.projectmanager.models.ProjectCostCategoryUpdateDto;

/**
 * Contains all methods related to ProjectCostCategory
 */
public class ProjectCostCategoryClient
{
    private ProjectManagerClient client;

    /**
     * Constructor for the ProjectCostCategory API collection
     *
     * @param client A {@link com.projectmanager.ProjectManagerClient} platform client
     */
    public ProjectCostCategoryClient(@NotNull ProjectManagerClient client) {
        super();
        this.client = client;
    }

    /**
     * Retrieves every cost category in the workspace, ordered by name, with whether each is the
     * default, the resource default or No Category. A workspace is given its initial categories
     * the first time they are retrieved.
     *
     * @return A {@link com.projectmanager.AstroResult} containing the results
     */
    public @NotNull AstroResult<ProjectCostCategoryDetailDto[]> retrieveProjectCostCategories()
    {
        RestRequest<ProjectCostCategoryDetailDto[]> r = new RestRequest<ProjectCostCategoryDetailDto[]>(this.client, "GET", "/api/data/project-costs/categories");
        return r.Call(new TypeToken<AstroResult<ProjectCostCategoryDetailDto[]>>() {}.getType());
    }

    /**
     * Creates a cost category in the workspace. Only Name is required, and it must not match
     * another category's name, ignoring case. A new category is grey and holds neither default
     * unless asked to; making it a default takes the role from the category that held it.
     *
     * @param body The data used to create the category
     * @return A {@link com.projectmanager.AstroResult} containing the results
     */
    public @NotNull AstroResult<ProjectCostCategoryDetailDto> createProjectCostCategory(@NotNull ProjectCostCategoryCreateDto body)
    {
        RestRequest<ProjectCostCategoryDetailDto> r = new RestRequest<ProjectCostCategoryDetailDto>(this.client, "POST", "/api/data/project-costs/categories");
        if (body != null) { r.AddBody(body); }
        return r.Call(new TypeToken<AstroResult<ProjectCostCategoryDetailDto>>() {}.getType());
    }

    /**
     * Renames or recolours a cost category, or makes it the default or the resource default. Only
     * the values sent are changed. Making a category a default takes the role from the category
     * that held it; costs keep their categories. No Category can't be renamed, but can be
     * recoloured and made either default.
     *
     * @param categoryId The unique identifier of the category
     * @param body The values to change
     * @return A {@link com.projectmanager.AstroResult} containing the results
     */
    public @NotNull AstroResult<ProjectCostCategoryDetailDto> updateProjectCostCategory(@NotNull String categoryId, @NotNull ProjectCostCategoryUpdateDto body)
    {
        RestRequest<ProjectCostCategoryDetailDto> r = new RestRequest<ProjectCostCategoryDetailDto>(this.client, "PUT", "/api/data/project-costs/categories/{categoryId}");
        r.AddPath("{categoryId}", categoryId == null ? "" : categoryId.toString());
        if (body != null) { r.AddBody(body); }
        return r.Call(new TypeToken<AstroResult<ProjectCostCategoryDetailDto>>() {}.getType());
    }

    /**
     * Deletes a cost category. Every cost in it, on any Project, moves to No Category, and so does
     * the default or resource default if the category held one. No Category can't be deleted.
     *
     * @param categoryId The unique identifier of the category
     * @return A {@link com.projectmanager.AstroResult} containing the results
     */
    public @NotNull AstroResult<Object> deleteProjectCostCategory(@NotNull String categoryId)
    {
        RestRequest<Object> r = new RestRequest<Object>(this.client, "DELETE", "/api/data/project-costs/categories/{categoryId}");
        r.AddPath("{categoryId}", categoryId == null ? "" : categoryId.toString());
        return r.Call(new TypeToken<AstroResult<Object>>() {}.getType());
    }
}
