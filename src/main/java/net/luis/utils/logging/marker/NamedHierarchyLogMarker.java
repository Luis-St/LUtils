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

import com.google.common.collect.Lists;
import org.jspecify.annotations.NonNull;

import java.util.*;

/**
 *
 * @author Luis-St
 *
 */

public record NamedHierarchyLogMarker(@NonNull List<String> nameSegments, @NonNull Optional<String> separator) implements LogMarker {
	
	public NamedHierarchyLogMarker(@NonNull String nameSegment, @NonNull Optional<String> separator) {
		Objects.requireNonNull(nameSegment, "Name segment must not be null");
		this(Lists.newArrayList(nameSegment), separator);
	}
	
	public NamedHierarchyLogMarker {
		Objects.requireNonNull(nameSegments, "List of name segments must not be null");
		Objects.requireNonNull(separator, "Separator must not be null");
		
		if (nameSegments.isEmpty()) {
			throw new IllegalArgumentException("List of name segments must not be empty");
		}
	}
	
	@Override
	public @NonNull String name() {
		return String.join(this.separator.orElse("."), this.nameSegments);
	}
	
	@Override
	public @NonNull String name(@NonNull Optional<String> separator) {
		Objects.requireNonNull(separator, "Separator must not be null");
		
		String sep = separator.orElseGet(() -> this.separator.orElseThrow(() -> new IllegalStateException("No seperator provided to built log marker name for hierarchy log marker")));
		return String.join(sep, this.nameSegments);
	}
}
