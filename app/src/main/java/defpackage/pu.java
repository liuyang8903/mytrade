package defpackage;

import net.metaquotes.channels.ChatDialog;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class pu {
    public static String a(ChatDialog chatDialog, String str) {
        if (!chatDialog.isChannel()) {
            if (chatDialog.isGroup()) {
                return "messages/" + b01.a(oi.a(chatDialog.getId()));
            }
            return "users/" + str + "/messages";
        }
        String inviteLink = chatDialog.getInviteLink();
        if (inviteLink == null || inviteLink.isEmpty()) {
            return "channels/" + b01.a(oi.a(chatDialog.getId()));
        }
        return "channels/" + inviteLink;
    }
}
