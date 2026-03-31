package defpackage;

import android.net.Uri;
import androidx.lifecycle.q;
import androidx.lifecycle.x;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import net.metaquotes.channels.ChatDialog;
import net.metaquotes.channels.ChatMessage;
import net.metaquotes.channels.e2;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class f00 extends lb3 {
    private final ho1 b = new ho1();
    private final ho1 c = new ho1(Boolean.FALSE);
    private final ho1 d;
    public final ho1 e;
    private final oh0 f;
    private final x g;
    private final e2 h;

    public f00(oh0 oh0Var, x xVar, e2 e2Var) {
        lh0 a;
        ho1 ho1Var = new ho1();
        this.d = ho1Var;
        this.e = new ho1();
        this.f = oh0Var;
        this.g = xVar;
        this.h = e2Var;
        Long k = k();
        if (k == null || (a = oh0Var.a(k.longValue())) == null) {
            return;
        }
        q(a.a());
        String c = a.c();
        if (c != null) {
            ho1Var.q(c);
        }
    }

    private Long k() {
        return (Long) this.g.b("chat_id");
    }

    private lh0 m() {
        Long k = k();
        if (this.f.a(k.longValue()) == null) {
            this.f.c(new lh0(k.longValue(), (String) this.d.f(), (List) this.b.f()));
        }
        return this.f.a(k.longValue());
    }

    private int o(List list, h9 h9Var) {
        if (list == null || h9Var == null) {
            return -1;
        }
        for (int i = 0; i < list.size(); i++) {
            if (((h9) list.get(i)).b() == h9Var.b()) {
                return i;
            }
        }
        return -1;
    }

    private void q(List list) {
        this.b.q(list);
        this.c.q(Boolean.valueOf(list.size() != 0));
    }

    public void g(h9 h9Var) {
        lh0 m = m();
        if (m != null) {
            m.a().add(h9Var);
            q(m.a());
        }
    }

    public void h() {
        s(null);
    }

    public void i(h9 h9Var) {
        int o;
        lh0 m = m();
        if (m == null || (o = o(m.a(), h9Var)) < 0) {
            return;
        }
        m.a().remove(o);
        q(m.a());
    }

    public q j() {
        return this.b;
    }

    public q l() {
        return this.d;
    }

    public q n() {
        return this.c;
    }

    public void p() {
        lh0 a;
        e2 e2Var;
        ChatDialog J;
        Long k = k();
        if (k == null || (a = this.f.a(k.longValue())) == null || (e2Var = this.h) == null || (J = e2Var.J(k.longValue())) == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = a.a().iterator();
        while (it.hasNext()) {
            arrayList.add(Uri.parse(((h9) it.next()).c()));
        }
        String c = a.c();
        String trim = c != null ? c.trim() : "";
        if (arrayList.isEmpty() && trim.isEmpty()) {
            return;
        }
        this.h.V0(J, trim, arrayList, a.d() != null ? Long.valueOf(a.d().getId()) : null);
        this.f.b(k.longValue());
        q(new ArrayList());
        h();
        this.d.q("");
    }

    public void r(String str) {
        lh0 m = m();
        if (m != null) {
            m.e(str);
            this.d.q(str);
        }
    }

    public void s(ChatMessage chatMessage) {
    }
}
