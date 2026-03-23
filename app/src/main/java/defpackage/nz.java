package defpackage;

import android.net.Uri;
import androidx.lifecycle.q;
import androidx.lifecycle.x;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import net.metaquotes.channels.ChatDialog;
import net.metaquotes.channels.ChatMessage;
import net.metaquotes.channels.d2;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class nz extends tx2 {
    private final gi1 n = new gi1();
    private final gi1 o = new gi1(Boolean.FALSE);
    private final gi1 p;
    public final gi1 q;
    private final if0 r;
    private final x s;
    private final d2 t;

    public nz(if0 if0Var, x xVar, d2 d2Var) {
        ff0 a;
        gi1 gi1Var = new gi1();
        this.p = gi1Var;
        this.q = new gi1();
        this.r = if0Var;
        this.s = xVar;
        this.t = d2Var;
        Long r = r();
        if (r == null || (a = if0Var.a(r.longValue())) == null) {
            return;
        }
        x(a.a());
        String c = a.c();
        if (c != null) {
            gi1Var.q(c);
        }
    }

    private Long r() {
        return (Long) this.s.b("chat_id");
    }

    private ff0 t() {
        Long r = r();
        if (this.r.a(r.longValue()) == null) {
            this.r.c(new ff0(r.longValue(), (String) this.p.f(), (List) this.n.f()));
        }
        return this.r.a(r.longValue());
    }

    private int v(List list, k9 k9Var) {
        if (list == null || k9Var == null) {
            return -1;
        }
        for (int i = 0; i < list.size(); i++) {
            if (((k9) list.get(i)).b() == k9Var.b()) {
                return i;
            }
        }
        return -1;
    }

    private void x(List list) {
        this.n.q(list);
        this.o.q(Boolean.valueOf(list.size() != 0));
    }

    public void m(k9 k9Var) {
        ff0 t = t();
        if (t != null) {
            t.a().add(k9Var);
            x(t.a());
        }
    }

    public void o() {
        z(null);
    }

    public void p(k9 k9Var) {
        int v;
        ff0 t = t();
        if (t == null || (v = v(t.a(), k9Var)) < 0) {
            return;
        }
        t.a().remove(v);
        x(t.a());
    }

    public q q() {
        return this.n;
    }

    public q s() {
        return this.p;
    }

    public q u() {
        return this.o;
    }

    public void w() {
        ff0 a;
        d2 d2Var;
        ChatDialog J;
        Long r = r();
        if (r == null || (a = this.r.a(r.longValue())) == null || (d2Var = this.t) == null || (J = d2Var.J(r.longValue())) == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = a.a().iterator();
        while (it.hasNext()) {
            arrayList.add(Uri.parse(((k9) it.next()).c()));
        }
        String c = a.c();
        String trim = c != null ? c.trim() : "";
        if (arrayList.isEmpty() && trim.isEmpty()) {
            return;
        }
        this.t.V0(J, trim, arrayList, a.d() != null ? Long.valueOf(a.d().getId()) : null);
        this.r.b(r.longValue());
        x(new ArrayList());
        o();
        this.p.q("");
    }

    public void y(String str) {
        ff0 t = t();
        if (t != null) {
            t.e(str);
            this.p.q(str);
        }
    }

    public void z(ChatMessage chatMessage) {
    }
}
