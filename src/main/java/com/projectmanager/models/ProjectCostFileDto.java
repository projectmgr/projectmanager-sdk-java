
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
 * A file attached to a project cost.
 */
public class ProjectCostFileDto
{
    private @NotNull String id;
    private @NotNull String name;
    private @NotNull String url;
    private @NotNull String createDate;
    private @Nullable String fileType;
    private @Nullable String fileTypeLabel;
    private @NotNull Integer size;

    /**
     * Primary constructor
     */
    public ProjectCostFileDto() {
    }

    /**
     * The unique identifier of the file.
     *
     * @return The field id
     */
    public @NotNull String getId() { return this.id; }
    /**
     * The unique identifier of the file.
     *
     * @param value The new value for id
     */
    public void setId(@NotNull String value) { this.id = value; }
    /**
     * The name of the file.
     *
     * @return The field name
     */
    public @NotNull String getName() { return this.name; }
    /**
     * The name of the file.
     *
     * @param value The new value for name
     */
    public void setName(@NotNull String value) { this.name = value; }
    /**
     * The address to download the file from.
     *
     * @return The field url
     */
    public @NotNull String getUrl() { return this.url; }
    /**
     * The address to download the file from.
     *
     * @param value The new value for url
     */
    public void setUrl(@NotNull String value) { this.url = value; }
    /**
     * When the file was attached.
     *
     * @return The field createDate
     */
    public @NotNull String getCreateDate() { return this.createDate; }
    /**
     * When the file was attached.
     *
     * @param value The new value for createDate
     */
    public void setCreateDate(@NotNull String value) { this.createDate = value; }
    /**
     * The type of the file.
     *
     * @return The field fileType
     */
    public @Nullable String getFileType() { return this.fileType; }
    /**
     * The type of the file.
     *
     * @param value The new value for fileType
     */
    public void setFileType(@Nullable String value) { this.fileType = value; }
    /**
     * A readable label for the type of the file.
     *
     * @return The field fileTypeLabel
     */
    public @Nullable String getFileTypeLabel() { return this.fileTypeLabel; }
    /**
     * A readable label for the type of the file.
     *
     * @param value The new value for fileTypeLabel
     */
    public void setFileTypeLabel(@Nullable String value) { this.fileTypeLabel = value; }
    /**
     * The size of the file, in bytes.
     *
     * @return The field size
     */
    public @NotNull Integer getSize() { return this.size; }
    /**
     * The size of the file, in bytes.
     *
     * @param value The new value for size
     */
    public void setSize(@NotNull Integer value) { this.size = value; }
};
