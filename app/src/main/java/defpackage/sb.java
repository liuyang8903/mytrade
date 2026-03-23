package defpackage;

import java.util.List;
import net.metaquotes.channels.ChatUser;
import net.metaquotes.channels.d2;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class sb {
    private final d2 a;

    public sb(d2 d2Var) {
        this.a = d2Var;
    }

    public static /* synthetic */ void a(sx0 sx0Var, Boolean bool) {
        if (sx0Var != null) {
            sx0Var.a(bool);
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

    public void d(ChatUser chatUser, boolean z, final sx0 sx0Var) {
        if (chatUser != null) {
            this.a.f1(chatUser.id, z, new f52() { // from class: rb
                @Override // defpackage.f52
                public final void a(Object obj) {
                    sb.a(sx0.this, (Boolean) obj);
                }

                @Override // defpackage.f52
                public /* synthetic */ void b(Exception exc) {
                    d52.a(this, exc);
                }
            });
        } else if (sx0Var != null) {
            sx0Var.a(Boolean.FALSE);
        }
    }
}
