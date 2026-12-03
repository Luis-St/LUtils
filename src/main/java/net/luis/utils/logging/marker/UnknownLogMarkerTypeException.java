/*
 * LUtils
 * Copyright (C) 2026 Luis Staudt
 *
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 *
 * This program is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU General Public License for more details.
 *
 * You should have received a copy of the GNU General Public License
 * along with this program. If not, see <https://www.gnu.org/licenses/>.
 */

package net.luis.utils.logging.marker;

import org.jspecify.annotations.Nullable;

/**
 *
 * @author Luis-St
 *
 */

public class UnknownLogMarkerTypeException extends IllegalStateException {
	
	public UnknownLogMarkerTypeException() {	}
	
	public UnknownLogMarkerTypeException(@Nullable String s) {
		super(s);
	}
	
	public UnknownLogMarkerTypeException(@Nullable String message, @Nullable Throwable cause) {
		super(message, cause);
	}
	
	public UnknownLogMarkerTypeException(@Nullable Throwable cause) {
		super(cause);
	}
}
