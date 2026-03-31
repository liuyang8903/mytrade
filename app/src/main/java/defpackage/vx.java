package defpackage;

import net.metaquotes.channels.ChatDialog;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class vx {
    public static boolean a(ChatDialog chatDialog) {
        if (chatDialog == null || chatDialog.permissions <= 0 || chatDialog.isClosed()) {
            return false;
        }
        return (chatDialog.isMql5SystemUser() && chatDialog.type == 1) ? false : true;
    }
}
