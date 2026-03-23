package defpackage;

import android.text.TextUtils;
import androidx.lifecycle.q;
import java.util.ArrayList;
import net.metaquotes.channels.ChatUser;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class an extends tx2 {
    private String n;
    private final sb o;
    private final gi1 p = new gi1();

    public an(sb sbVar) {
        this.o = sbVar;
    }

    private boolean o(String str, String str2) {
        return !TextUtils.isEmpty(str) && str.toLowerCase().contains(str2.toLowerCase());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void q(sx0 sx0Var, Boolean bool) {
        if (bool.booleanValue()) {
            s(this.n);
        }
        if (sx0Var != null) {
            sx0Var.a(bool);
        }
    }

    public q p() {
        return this.p;
    }

    public void r() {
        this.p.q(this.o.b());
    }

    public void s(String str) {
        this.n = str;
        if (TextUtils.isEmpty(str)) {
            r();
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (ChatUser chatUser : this.o.b()) {
            if (o(chatUser.name, str) || o(chatUser.login, str)) {
                arrayList.add(chatUser);
            }
        }
        this.p.q(arrayList);
    }

    public void t(ChatUser chatUser, final sx0 sx0Var) {
        this.o.d(chatUser, false, new sx0() { // from class: zm
            @Override // defpackage.sx0
            public final void a(Object obj) {
                an.this.q(sx0Var, (Boolean) obj);
            }
        });
    }
}
