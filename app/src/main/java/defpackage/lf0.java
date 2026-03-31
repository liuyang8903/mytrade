package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.text.TextUtils;
import net.metaquotes.channels.ChatDialog;
import net.metaquotes.channels.e2;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class lf0 {
    public static String a(ChatDialog chatDialog) {
        return (chatDialog == null || TextUtils.isEmpty(chatDialog.name)) ? "" : chatDialog.name;
    }

    public static String b(Resources resources) {
        if (resources == null) {
            return null;
        }
        return new String(Character.toChars(128193)) + " " + resources.getString(hb2.z);
    }

    public static String c(Resources resources) {
        if (resources == null) {
            return null;
        }
        return new String(Character.toChars(128247)) + " " + resources.getString(hb2.C);
    }

    public static String d(Resources resources) {
        if (resources == null) {
            return null;
        }
        return new String(Character.toChars(127909)) + " " + resources.getString(hb2.A0);
    }

    public static String e(ChatDialog chatDialog, Resources resources) {
        if (resources == null) {
            return "";
        }
        if ((chatDialog.titleMessageFlags & 8) != 0) {
            short s = chatDialog.titleMime;
            return s == 1 ? c(resources) : s == 2 ? d(resources) : b(resources);
        }
        String str = chatDialog.titleMessage;
        return str != null ? str.trim() : chatDialog.type == 3 ? chatDialog.description : "";
    }

    public static String f(e2 e2Var, ChatDialog chatDialog, Context context) {
        short s = chatDialog.type;
        if ((s == 3 || s == 2) && context != null) {
            return context.getString(hb2.z0, String.valueOf(chatDialog.totalUsers));
        }
        String M = e2Var.M(chatDialog.id);
        if (TextUtils.isEmpty(M)) {
            return null;
        }
        return M;
    }
}
