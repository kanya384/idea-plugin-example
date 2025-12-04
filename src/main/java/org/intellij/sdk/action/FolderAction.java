package org.intellij.sdk.action;

import com.intellij.openapi.actionSystem.AnAction;
import com.intellij.openapi.actionSystem.AnActionEvent;
import com.intellij.openapi.actionSystem.CommonDataKeys;
import com.intellij.openapi.ui.Messages;
import com.intellij.openapi.vfs.VirtualFile;


public class FolderAction extends AnAction {
    @Override
    public void actionPerformed(AnActionEvent e) {
        // Implement your action logic here
        VirtualFile file = e.getData(CommonDataKeys.VIRTUAL_FILE);

        Messages.showInfoMessage(
                "Selected folder: " + file.getName(),
                "Folder Name"
        );
    }

    @Override
    public void update(AnActionEvent e) {
        // Optional: Enable/disable the action based on the context (e.g., selected tree item)
        // e.getPresentation().setEnabledAndVisible(true); // or false based on your logic
        VirtualFile file = e.getData(CommonDataKeys.VIRTUAL_FILE);

        e.getPresentation().setEnabledAndVisible(file != null && file.isDirectory());
    }
}
