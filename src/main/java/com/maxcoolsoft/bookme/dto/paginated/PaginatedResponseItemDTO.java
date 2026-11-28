package com.maxcoolsoft.bookme.dto.paginated;

//import com.example.springexercise01.dto.ItemDTO;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class PaginatedResponseItemDTO {
//    private List<ItemDTO> list;
    private long dataCount;
}
