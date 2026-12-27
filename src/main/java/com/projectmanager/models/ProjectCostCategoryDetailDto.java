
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
 * A workspace category for project costs, with the roles it holds in the workspace. Returned by
 * the category endpoints for the category picker and editor; a cost's own category carries only
 * its id, name and colour.
 */
public class ProjectCostCategoryDetailDto
{
    private @NotNull String id;
    private @NotNull String name;
    private @NotNull String colour;
    private @NotNull Boolean isDefault;
    private @NotNull Boolean isResourceDefault;
    private @NotNull Boolean isSystem;

    /**
     * Primary constructor
     */
    public ProjectCostCategoryDetailDto() {
    }

    /**
     * The unique identifier of the category.
     *
     * @return The field id
     */
    public @NotNull String getId() { return this.id; }
    /**
     * The unique identifier of the category.
     *
     * @param value The new value for id
     */
    public void setId(@NotNull String value) { this.id = value; }
    /**
     * The name of the category.
     *
     * @return The field name
     */
    public @NotNull String getName() { return this.name; }
    /**
     * The name of the category.
     *
     * @param value The new value for name
     */
    public void setName(@NotNull String value) { this.name = value; }
    /**
     * The colour the category is shown in.
     *
     * @return The field colour
     */
    public @NotNull String getColour() { return this.colour; }
    /**
     * The colour the category is shown in.
     *
     * @param value The new value for colour
     */
    public void setColour(@NotNull String value) { this.colour = value; }
    /**
     * True if this is the category a cost gets when it's created without one. Exactly one
     * category in the workspace is the default.
     *
     * @return The field isDefault
     */
    public @NotNull Boolean getIsDefault() { return this.isDefault; }
    /**
     * True if this is the category a cost gets when it's created without one. Exactly one
     * category in the workspace is the default.
     *
     * @param value The new value for isDefault
     */
    public void setIsDefault(@NotNull Boolean value) { this.isDefault = value; }
    /**
     * True if this is the category new resource costs get. Exactly one category in the workspace
     * is the resource default.
     *
     * @return The field isResourceDefault
     */
    public @NotNull Boolean getIsResourceDefault() { return this.isResourceDefault; }
    /**
     * True if this is the category new resource costs get. Exactly one category in the workspace
     * is the resource default.
     *
     * @param value The new value for isResourceDefault
     */
    public void setIsResourceDefault(@NotNull Boolean value) { this.isResourceDefault = value; }
    /**
     * True for "No Category", which every workspace has. It can't be renamed or deleted, but it
     * can be given a colour and made the default or the resource default. A deleted category's
     * costs, and any default it held, move to it.
     *
     * @return The field isSystem
     */
    public @NotNull Boolean getIsSystem() { return this.isSystem; }
    /**
     * True for "No Category", which every workspace has. It can't be renamed or deleted, but it
     * can be given a colour and made the default or the resource default. A deleted category's
     * costs, and any default it held, move to it.
     *
     * @param value The new value for isSystem
     */
    public void setIsSystem(@NotNull Boolean value) { this.isSystem = value; }
};
