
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
 * A workspace Tag on a project cost. Each cost can have zero, one or many tags to help you
 * classify it.
 */
public class ProjectCostTagDto
{
    private @NotNull String id;
    private @NotNull String name;
    private @NotNull String color;

    /**
     * Primary constructor
     */
    public ProjectCostTagDto() {
    }

    /**
     * The unique identifier of the Tag.
     *
     * @return The field id
     */
    public @NotNull String getId() { return this.id; }
    /**
     * The unique identifier of the Tag.
     *
     * @param value The new value for id
     */
    public void setId(@NotNull String value) { this.id = value; }
    /**
     * The name of the Tag.
     *
     * @return The field name
     */
    public @NotNull String getName() { return this.name; }
    /**
     * The name of the Tag.
     *
     * @param value The new value for name
     */
    public void setName(@NotNull String value) { this.name = value; }
    /**
     * The color that will be used to represent this Tag visually, in HTML RGB syntax such as
     * `#0088FF`.
     *
     * @return The field color
     */
    public @NotNull String getColor() { return this.color; }
    /**
     * The color that will be used to represent this Tag visually, in HTML RGB syntax such as
     * `#0088FF`.
     *
     * @param value The new value for color
     */
    public void setColor(@NotNull String value) { this.color = value; }
};
