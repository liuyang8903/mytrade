package defpackage;

import java.util.List;
import net.metaquotes.channels.ChatUser;
import net.metaquotes.channels.e2;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class wb {
    private final e2 a;

    public wb(e2 e2Var) {
        this.a = e2Var;
    }

    public static /* synthetic */ void a(e21 e21Var, Boolean bool) {
        if (e21Var != null) {
            e21Var.a(bool);
        }
    }

    public List b() {
        return this.a.c0();
    }

    public boolean c(ChatUser chatUser) {
        if (chatUser == null) {
            return false;
        }
        for (ChatUser chatUser2 : this.a.c0()) {
            if (chatUser2 != null && chatUser2.id == chatUser.id) {
                return true;
            }
        }
        return false;
    }

    public void d(ChatUser chatUser, boolean z, final e21 e21Var) {
        if (chatUser != null) {
            this.a.f1(chatUser.id, z, new af2() { // from class: vb
                @Override // defpackage.af2
                public final void a(Object obj) {
                    wb.a(e21.this, (Boolean) obj);
                }

                @Override // defpackage.af2
                public /* synthetic */ void b(Exception exc) {
                    ye2.a(this, exc);
                }
            });
        } else if (e21Var != null) {
            e21Var.a(Boolean.FALSE);
        }
    }
}
