package defpackage;

import android.content.res.Resources;
import java.util.Locale;
import net.metaquotes.channels.ChatDialog;
import net.metaquotes.channels.ChatMessage;
import net.metaquotes.channels.ChatServiceMessage;
import net.metaquotes.channels.ChatUser;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class ie1 {
    public String a(Resources resources, ChatMessage chatMessage, ChatDialog chatDialog, ChatUser chatUser) {
        boolean z = chatDialog != null && chatDialog.type == 3;
        String a = jd0.a(chatDialog);
        if (resources == null) {
            return "";
        }
        String str = chatMessage.payload;
        Object b = chatUser == null ? "?" : ty.b(chatUser);
        if (chatMessage instanceof ChatServiceMessage) {
            short subType = ((ChatServiceMessage) chatMessage).getSubType();
            if (subType == 251) {
                return resources.getString(x12.r0, b);
            }
            switch (subType) {
                case 1:
                    return resources.getString(x12.g0, b, str);
                case 2:
                    return z ? resources.getString(x12.m0, a, str) : resources.getString(x12.l0, b, str);
                case 3:
                    if (z) {
                        return resources.getString(x12.j0, a);
                    }
                    if (!"ar".equals(Locale.getDefault().getLanguage())) {
                        return resources.getString(x12.O, a);
                    }
                    return a + resources.getString(x12.O);
                case 4:
                    return resources.getString(x12.h0, b);
                case 5:
                    return z ? resources.getString(x12.d0) : resources.getString(x12.c0, b);
                case 6:
                    return z ? resources.getString(x12.o0, str) : resources.getString(x12.n0, b, str);
                case 7:
                    return z ? resources.getString(x12.f0, str) : resources.getString(x12.e0, b, str);
                default:
                    switch (subType) {
                        case 253:
                            if (z) {
                                return resources.getString(x12.i0, a);
                            }
                            if (!"ar".equals(Locale.getDefault().getLanguage())) {
                                return resources.getString(x12.N, a);
                            }
                            return a + resources.getString(x12.N);
                        case 254:
                            return resources.getString(x12.k0, b);
                        case 255:
                            return z ? resources.getString(x12.q0) : resources.getString(x12.p0, b);
                    }
            }
        }
        return str;
    }
}
