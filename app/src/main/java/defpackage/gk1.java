package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import net.metaquotes.channels.ChatDialog;
import net.metaquotes.channels.ChatMessage;
import net.metaquotes.channels.ChatServiceMessage;
import net.metaquotes.channels.MessageAttachment;
import net.metaquotes.channels.e2;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class gk1 extends lb3 {
    private final a90 b;
    private final sp2 c;
    private final lt0 d;
    private final ih0 e;
    private final ir2 f = new ir2();
    private qy1 g;
    private final e2 h;

    public gk1(a90 a90Var, sp2 sp2Var, lt0 lt0Var, ih0 ih0Var, e2 e2Var) {
        this.b = a90Var;
        this.c = sp2Var;
        this.d = lt0Var;
        this.e = ih0Var;
        this.h = e2Var;
    }

    private List g(long j, long j2) {
        boolean z;
        boolean z2;
        boolean z3;
        ArrayList arrayList = new ArrayList();
        ChatDialog J = this.h.J(j2);
        ChatMessage k0 = this.h.k0(j);
        if (J != null && k0 != null && !(k0 instanceof ChatServiceMessage)) {
            boolean z4 = k0.author == this.h.D();
            boolean z5 = (k0.isPending() || k0.isError()) ? false : true;
            boolean z6 = true;
            for (MessageAttachment messageAttachment : k0.getAttachments()) {
                if (messageAttachment == null || !this.e.d(messageAttachment)) {
                    z6 = false;
                }
            }
            if (J.isClosed()) {
                z = false;
                z2 = false;
            } else {
                z = z4 || J.hasPermissionAdmin() || J.hasPermissionModerator();
                z2 = z5 && vx.a(J);
            }
            boolean z7 = z5 && z6;
            boolean z8 = z5 && z6 && k0.getAttachments().size() == 1;
            boolean isEmpty = k0.getAttachments().isEmpty();
            boolean z9 = z5 && !z4;
            if (z2) {
                z3 = z9;
                arrayList.add(new bv(ma2.b0, hb2.f1, ea2.J, t92.F, k0.id, J.id));
            } else {
                z3 = z9;
            }
            if (z7) {
                arrayList.add(new bv(ma2.Z, hb2.P, ea2.s, t92.F, k0.id, J.id));
            }
            if (z8) {
                arrayList.add(new bv(ma2.h0, hb2.P1, ea2.O, t92.F, k0.id, J.id));
            }
            if (isEmpty) {
                arrayList.add(new bv(ma2.S, hb2.K0, ea2.o, t92.F, k0.id, J.id));
            }
            if (z3) {
                arrayList.add(new bv(ma2.R, hb2.D0, ea2.K, t92.F, t92.B, k0.id, J.id));
            }
            if (z) {
                arrayList.add(new bv(ma2.X, hb2.M0, ea2.p, t92.B, k0.id, J.id));
            }
        }
        return arrayList;
    }

    private void h(n80 n80Var) {
        ChatMessage k0;
        String str;
        if (!(n80Var instanceof bv) || (k0 = this.h.k0(((bv) n80Var).g())) == null || (str = k0.payload) == null) {
            return;
        }
        this.b.a(str);
    }

    private void i(n80 n80Var) {
        if (n80Var instanceof bv) {
            bv bvVar = (bv) n80Var;
            ChatDialog J = this.h.J(bvVar.f());
            ChatMessage k0 = this.h.k0(bvVar.g());
            if (k0 == null || J == null) {
                return;
            }
            Iterator<MessageAttachment> it = k0.getAttachments().iterator();
            while (it.hasNext()) {
                this.h.H(J, it.next().getId());
            }
            this.h.H(J, k0.id);
        }
    }

    private void j(n80 n80Var) {
        if (n80Var instanceof bv) {
            this.d.a(this.h.k0(((bv) n80Var).g()));
        }
    }

    private void o(n80 n80Var) {
        if (n80Var instanceof bv) {
            this.c.a(this.h.k0(((bv) n80Var).g()));
        }
    }

    public ho1 k() {
        return this.f;
    }

    public void l(long j, long j2) {
        this.f.q(g(j, j2));
    }

    public void m(n80 n80Var) {
        if (n80Var.c() == ma2.S) {
            h(n80Var);
        } else if (n80Var.c() != ma2.g0) {
            if (n80Var.c() == ma2.X) {
                i(n80Var);
            } else if (n80Var.c() == ma2.Z) {
                j(n80Var);
            } else if (n80Var.c() == ma2.h0) {
                o(n80Var);
            }
        }
        qy1 qy1Var = this.g;
        if (qy1Var != null) {
            qy1Var.b(n80Var);
        }
    }

    public gk1 n(qy1 qy1Var) {
        this.g = qy1Var;
        return this;
    }
}
