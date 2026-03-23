package defpackage;

import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class t33 implements s33 {
    private final t52 a;
    private final si0 b;
    private final ze2 c;
    private final ze2 d;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class a extends si0 {
        a(t52 t52Var) {
            super(t52Var);
        }

        @Override // defpackage.ze2
        protected String e() {
            return "INSERT OR REPLACE INTO `WorkProgress` (`work_spec_id`,`progress`) VALUES (?,?)";
        }

        @Override // defpackage.si0
        protected /* bridge */ /* synthetic */ void i(lk2 lk2Var, Object obj) {
            g03.a(obj);
            k(lk2Var, null);
        }

        protected void k(lk2 lk2Var, r33 r33Var) {
            throw null;
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class b extends ze2 {
        b(t52 t52Var) {
            super(t52Var);
        }

        @Override // defpackage.ze2
        public String e() {
            return "DELETE from WorkProgress where work_spec_id=?";
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class c extends ze2 {
        c(t52 t52Var) {
            super(t52Var);
        }

        @Override // defpackage.ze2
        public String e() {
            return "DELETE FROM WorkProgress";
        }
    }

    public t33(t52 t52Var) {
        this.a = t52Var;
        this.b = new a(t52Var);
        this.c = new b(t52Var);
        this.d = new c(t52Var);
    }

    public static List c() {
        return Collections.EMPTY_LIST;
    }

    @Override // defpackage.s33
    public void a(String str) {
        this.a.d();
        lk2 b2 = this.c.b();
        b2.p(1, str);
        try {
            this.a.e();
            try {
                b2.t();
                this.a.D();
            } finally {
                this.a.i();
            }
        } finally {
            this.c.h(b2);
        }
    }

    @Override // defpackage.s33
    public void b() {
        this.a.d();
        lk2 b2 = this.d.b();
        try {
            this.a.e();
            try {
                b2.t();
                this.a.D();
            } finally {
                this.a.i();
            }
        } finally {
            this.d.h(b2);
        }
    }
}
