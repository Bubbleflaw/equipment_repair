package com.oamic.xiaomi.springboot_demo.entity;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serial;
import java.time.LocalDateTime;

/**
 * @author hwq
 * @createTime 2025/9/8
 * @describe
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
@TableName("t_repair_record")
public class RepairRecord {

    @Serial
    private static final long serialVersionUID = 1L;

    /*
     * 主键
     */
    @TableId(value = "id")
    private Long id;

    /*
     * 设备名称
     */
    private String equipmentName;

    /*
     * 维修内容
     */
    private String repairContent;

    /*
     * 维修人
     */
    private Long userId;

    /*
     * 创建时间
     */
    private LocalDateTime createTime;

    /*
     * 更新时间
     */
    private LocalDateTime updateTime;


    /*
     * 创建人
     */
    private Long createId;

    /*
     * 修改人
     */
    private Long updateId;

//    @TableLogic
    private Integer deleted;
}
