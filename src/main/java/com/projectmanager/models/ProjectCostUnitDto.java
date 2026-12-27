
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
 * A workspace unit of measure for project costs, such as Each, Hour or Day.
 */
public class ProjectCostUnitDto
{
    private @NotNull String id;
    private @NotNull String name;

    /**
     * Primary constructor
     */
    public ProjectCostUnitDto() {
    }

    /**
     * The unique identifier of the unit.
     *
     * @return The field id
     */
    public @NotNull String getId() { return this.id; }
    /**
     * The unique identifier of the unit.
     *
     * @param value The new value for id
     */
    public void setId(@NotNull String value) { this.id = value; }
    /**
     * The name of the unit.
     *
     * @return The field name
     */
    public @NotNull String getName() { return this.name; }
    /**
     * The name of the unit.
     *
     * @param value The new value for name
     */
    public void setName(@NotNull String value) { this.name = value; }
};
