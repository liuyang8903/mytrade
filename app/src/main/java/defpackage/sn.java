package defpackage;

import android.text.TextUtils;
import androidx.lifecycle.q;
import java.util.ArrayList;
import net.metaquotes.channels.ChatUser;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class sn extends lb3 {
    private String b;
    private final wb c;
    private final ho1 d = new ho1();

    public sn(wb wbVar) {
        this.c = wbVar;
    }

    private boolean h(String str, String str2) {
        return !TextUtils.isEmpty(str) && str.toLowerCase().contains(str2.toLowerCase());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void j(e21 e21Var, Boolean bool) {
        if (bool.booleanValue()) {
            l(this.b);
        }
        if (e21Var != null) {
            e21Var.a(bool);
        }
    }

    public q i() {
        return this.d;
    }

    public void k() {
        this.d.q(this.c.b());
    }

    public void l(String str) {
        this.b = str;
        if (TextUtils.isEmpty(str)) {
            k();
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (ChatUser chatUser : this.c.b()) {
            if (h(chatUser.name, str) || h(chatUser.login, str)) {
                arrayList.add(chatUser);
            }
        }
        this.d.q(arrayList);
    }

    public void m(ChatUser chatUser, final e21 e21Var) {
        this.c.d(chatUser, false, new e21() { // from class: rn
            @Override // defpackage.e21
            public final void a(Object obj) {
                sn.this.j(e21Var, (Boolean) obj);
            }
        });
    }
}
