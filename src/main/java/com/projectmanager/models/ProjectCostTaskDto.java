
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
import org.jetbrains.annotations.Nullable;

/**
 * The task a project cost belongs to.
 */
public class ProjectCostTaskDto
{
    private @NotNull String id;
    private @NotNull String name;
    private @Nullable String shortId;
    private @NotNull String wbs;

    /**
     * Primary constructor
     */
    public ProjectCostTaskDto() {
    }

    /**
     * The unique identifier of the task.
     *
     * @return The field id
     */
    public @NotNull String getId() { return this.id; }
    /**
     * The unique identifier of the task.
     *
     * @param value The new value for id
     */
    public void setId(@NotNull String value) { this.id = value; }
    /**
     * The name of the task.
     *
     * @return The field name
     */
    public @NotNull String getName() { return this.name; }
    /**
     * The name of the task.
     *
     * @param value The new value for name
     */
    public void setName(@NotNull String value) { this.name = value; }
    /**
     * The task's short ID, unique within the workspace.
     *
     * @return The field shortId
     */
    public @Nullable String getShortId() { return this.shortId; }
    /**
     * The task's short ID, unique within the workspace.
     *
     * @param value The new value for shortId
     */
    public void setShortId(@Nullable String value) { this.shortId = value; }
    /**
     * The task's WBS number within its project, such as 1.2.3.
     *
     * @return The field wbs
     */
    public @NotNull String getWbs() { return this.wbs; }
    /**
     * The task's WBS number within its project, such as 1.2.3.
     *
     * @param value The new value for wbs
     */
    public void setWbs(@NotNull String value) { this.wbs = value; }
};
