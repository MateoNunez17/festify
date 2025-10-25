package com.wesovilabs.festify.dto.request;
import jakarta.validation.constraints.*;

import java.util.List;

public record ArtistRequest(

        @NotBlank(message = "El nombre del artista es obligatorio")
        @Size(max = 255, message = "El nombre no puede superara los 255 caracteres")
        String name,

        @NotNull(message = "Debes indicar al menos un genero")
        @Size(min = 1, message = "Debe tener al menos un genero")
        List<String>genres,

        @NotBlank(message = "El país es obligatorio")
        @Pattern(regexp = "^[A-Z]{2}$", message = "El país debe tener el formato de dos letras (por ejemplo, ES, US)")
        String country,

        @PositiveOrZero(message = "el numero de oyentes no puede ser inferior a 0")
        Integer listeners,

        @Pattern(regexp = "^Activo|Borrador$", message = "El estado del artista debe ser Activo o Borrador")
        String status,

        @Max(value = 2000, message = "no se permiten mas de 2000 caracteres")
        String biography

)   {}
