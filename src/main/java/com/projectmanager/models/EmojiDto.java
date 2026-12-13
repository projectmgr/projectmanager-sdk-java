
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
 * An emoji the user adds to or removes from a discussion comment as their reaction.
 */
public class EmojiDto
{
    private @NotNull String name;

    /**
     * Primary constructor
     */
    public EmojiDto() {
    }

    /**
     * The emoji's shortcode, including its colons, for example ":thumbsup:".
     *
     * @return The field name
     */
    public @NotNull String getName() { return this.name; }
    /**
     * The emoji's shortcode, including its colons, for example ":thumbsup:".
     *
     * @param value The new value for name
     */
    public void setName(@NotNull String value) { this.name = value; }
};
