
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

import org.jetbrains.annotations.Nullable;

/**
 * The values a history line records.
 */
public class HistoryDataDto
{
    private @Nullable Object from;
    private @Nullable Object to;
    private @Nullable Object type;

    /**
     * Primary constructor
     */
    public HistoryDataDto() {
    }

    /**
     * The value before the change, or null when there was none.
     *
     * @return The field from
     */
    public @Nullable Object getFrom() { return this.from; }
    /**
     * The value before the change, or null when there was none.
     *
     * @param value The new value for from
     */
    public void setFrom(@Nullable Object value) { this.from = value; }
    /**
     * The value after the change, or null when there is none.
     *
     * @return The field to
     */
    public @Nullable Object getTo() { return this.to; }
    /**
     * The value after the change, or null when there is none.
     *
     * @param value The new value for to
     */
    public void setTo(@Nullable Object value) { this.to = value; }
    /**
     * Extra detail some lines carry, such as the date of the project version a restore went back
     * to.
     *
     * @return The field type
     */
    public @Nullable Object getType() { return this.type; }
    /**
     * Extra detail some lines carry, such as the date of the project version a restore went back
     * to.
     *
     * @param value The new value for type
     */
    public void setType(@Nullable Object value) { this.type = value; }
};
