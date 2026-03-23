package defpackage;

import net.metaquotes.channels.ChatDialog;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class dx {
    public static boolean a(ChatDialog chatDialog) {
        if (chatDialog == null || chatDialog.permissions <= 0 || chatDialog.isClosed()) {
            return false;
        }
        return (chatDialog.isMql5SystemUser() && chatDialog.type == 1) ? false : true;
    }
}
