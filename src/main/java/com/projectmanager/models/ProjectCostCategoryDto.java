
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
 * A workspace category for project costs, such as Materials or Travel.
 */
public class ProjectCostCategoryDto
{
    private @NotNull String id;
    private @NotNull String name;
    private @NotNull String colour;

    /**
     * Primary constructor
     */
    public ProjectCostCategoryDto() {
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
};
