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

@FunctionalInterface
public interface LogMarker {
	
	static final LogMarker EMPTY = new LogMarker() {
		@Override
		public @NonNull String name() {
			return "";
		}
	};
	
	static @NonNull LogMarker create(@NonNull String name) {
		return new NamedLogMarker(name);
	}
	
	@NonNull String name();
	
	default @NonNull String name(@NonNull Optional<String> separator) {
		Objects.requireNonNull(separator, "Separator must not be null");
		return this.name();
	}
	
	default @NonNull LogMarker createChildMarker(@NonNull String name) {
		Objects.requireNonNull(name, "Name must not be null");
		if (this == EMPTY) {
			return EMPTY;
		}
		
		return switch (this) {
			case NamedLogMarker named -> new NamedHierarchyLogMarker(Lists.newArrayList(named.name(), name), Optional.empty());
			case NamedHierarchyLogMarker hierarchy -> {
				List<String> nameSegments = Lists.newArrayList(hierarchy.nameSegments());
				nameSegments.add(name);
				yield new NamedHierarchyLogMarker(nameSegments, hierarchy.separator());
			}
			default -> throw new UnknownLogMarkerTypeException("Log marker type " + this.getClass().getSimpleName() + " is not supported by the default implementation");
		};
	}
}
