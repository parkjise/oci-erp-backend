
package com.ocic.onerp.fcm.fa.asset.dto;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import java.util.List;

@Getter
@Setter
@ToString
public class FAMastrRegistSaveRequest {
    private FAMastrRegistMaster header;
    private List<FAMastrRegistDetail> detailList;
}
