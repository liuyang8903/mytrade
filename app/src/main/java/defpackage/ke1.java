package defpackage;

import java.util.Iterator;
import net.metaquotes.channels.ChatDialog;
import net.metaquotes.channels.ChatMessage;
import net.metaquotes.channels.MessageAttachment;
import net.metaquotes.channels.d2;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class ke1 extends tx2 {
    private final v70 n;
    private final pe2 o;
    private final np0 p;
    private final cf0 q;
    private final bg2 r = new bg2();
    private pq1 s;
    private final d2 t;

    public ke1(v70 v70Var, pe2 pe2Var, np0 np0Var, cf0 cf0Var, d2 d2Var) {
        this.n = v70Var;
        this.o = pe2Var;
        this.p = np0Var;
        this.q = cf0Var;
        this.t = d2Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0133  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private java.util.List m(long r26, long r28) {
        /*
            Method dump skipped, instructions count: 331
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ke1.m(long, long):java.util.List");
    }

    private void o(i70 i70Var) {
        ChatMessage k0;
        String str;
        if (!(i70Var instanceof ju) || (k0 = this.t.k0(((ju) i70Var).g())) == null || (str = k0.payload) == null) {
            return;
        }
        this.n.a(str);
    }

    private void p(i70 i70Var) {
        if (i70Var instanceof ju) {
            ju juVar = (ju) i70Var;
            ChatDialog J = this.t.J(juVar.f());
            ChatMessage k0 = this.t.k0(juVar.g());
            if (k0 == null || J == null) {
                return;
            }
            Iterator<MessageAttachment> it = k0.getAttachments().iterator();
            while (it.hasNext()) {
                this.t.H(J, it.next().getId());
            }
            this.t.H(J, k0.id);
        }
    }

    private void q(i70 i70Var) {
        if (i70Var instanceof ju) {
            this.p.a(this.t.k0(((ju) i70Var).g()));
        }
    }

    private void v(i70 i70Var) {
        if (i70Var instanceof ju) {
            this.o.a(this.t.k0(((ju) i70Var).g()));
        }
    }

    public gi1 r() {
        return this.r;
    }

    public void s(long j, long j2) {
        this.r.q(m(j, j2));
    }

    public void t(i70 i70Var) {
        if (i70Var.c() == c12.V) {
            o(i70Var);
        } else if (i70Var.c() != c12.j0) {
            if (i70Var.c() == c12.a0) {
                p(i70Var);
            } else if (i70Var.c() == c12.c0) {
                q(i70Var);
            } else if (i70Var.c() == c12.k0) {
                v(i70Var);
            }
        }
        pq1 pq1Var = this.s;
        if (pq1Var != null) {
            pq1Var.b(i70Var);
        }
    }

    public ke1 u(pq1 pq1Var) {
        this.s = pq1Var;
        return this;
    }
}
