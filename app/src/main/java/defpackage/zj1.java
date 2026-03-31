package defpackage;

import android.content.res.Resources;
import java.util.Locale;
import net.metaquotes.channels.ChatDialog;
import net.metaquotes.channels.ChatMessage;
import net.metaquotes.channels.ChatServiceMessage;
import net.metaquotes.channels.ChatUser;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class zj1 {
    public String a(Resources resources, ChatMessage chatMessage, ChatDialog chatDialog, ChatUser chatUser) {
        boolean z = chatDialog != null && chatDialog.type == 3;
        String a = lf0.a(chatDialog);
        if (resources == null) {
            return "";
        }
        String str = chatMessage.payload;
        Object b = chatUser == null ? "?" : lz.b(chatUser);
        if (chatMessage instanceof ChatServiceMessage) {
            short subType = ((ChatServiceMessage) chatMessage).getSubType();
            if (subType == 251) {
                return resources.getString(hb2.r0, b);
            }
            switch (subType) {
                case 1:
                    return resources.getString(hb2.g0, b, str);
                case 2:
                    return z ? resources.getString(hb2.m0, a, str) : resources.getString(hb2.l0, b, str);
                case 3:
                    if (z) {
                        return resources.getString(hb2.j0, a);
                    }
                    if (!"ar".equals(Locale.getDefault().getLanguage())) {
                        return resources.getString(hb2.O, a);
                    }
                    return a + resources.getString(hb2.O);
                case 4:
                    return resources.getString(hb2.h0, b);
                case 5:
                    return z ? resources.getString(hb2.d0) : resources.getString(hb2.c0, b);
                case 6:
                    return z ? resources.getString(hb2.o0, str) : resources.getString(hb2.n0, b, str);
                case 7:
                    return z ? resources.getString(hb2.f0, str) : resources.getString(hb2.e0, b, str);
                default:
                    switch (subType) {
                        case 253:
                            if (z) {
                                return resources.getString(hb2.i0, a);
                            }
                            if (!"ar".equals(Locale.getDefault().getLanguage())) {
                                return resources.getString(hb2.N, a);
                            }
                            return a + resources.getString(hb2.N);
                        case 254:
                            return resources.getString(hb2.k0, b);
                        case 255:
                            return z ? resources.getString(hb2.q0) : resources.getString(hb2.p0, b);
                    }
            }
        }
        return str;
    }
}
