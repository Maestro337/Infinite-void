package com.example.voidnew;

import oshi.SystemInfo;
import oshi.hardware.*;
import org.springframework.stereotype.Component;

@Component
public class CheckingComponents {

    public String checkHardware() {
        StringBuilder result = new StringBuilder();
        SystemInfo systemInfo = new SystemInfo();
        HardwareAbstractionLayer hardware = systemInfo.getHardware();

        CentralProcessor processor = hardware.getProcessor();
        result.append("Процессор: ").append(processor.getProcessorIdentifier().getName()).append("\n");
        result.append("Количество ядер: ").append(processor.getLogicalProcessorCount()).append("\n");

        GlobalMemory memory = hardware.getMemory();
        result.append("Общая память: ").append(formatBytes(memory.getTotal())).append("\n");
        result.append("Доступно памяти: ").append(formatBytes(memory.getAvailable())).append("\n");

        result.append("\nДиски:\n");
        for (HWDiskStore disk : hardware.getDiskStores()) {
            result.append("• ").append(disk.getModel()).append(" - ").append(formatBytes(disk.getSize())).append("\n");
        }

        result.append("\nГрафические карты:\n");
        for (GraphicsCard graphicsCard : hardware.getGraphicsCards()) {
            result.append("• ").append(graphicsCard.getName()).append("\n");
        }

        return result.toString();
    }

    private String formatBytes(long bytes) {
        long gb = bytes / (1024 * 1024 * 1024);
        return gb + " GB";
    }
}