package defpackage;

import android.database.Cursor;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class pl2 implements ol2 {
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
            return "INSERT OR REPLACE INTO `SystemIdInfo` (`work_spec_id`,`generation`,`system_id`) VALUES (?,?,?)";
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // defpackage.si0
        /* renamed from: k, reason: merged with bridge method [inline-methods] */
        public void i(lk2 lk2Var, ml2 ml2Var) {
            lk2Var.p(1, ml2Var.a);
            lk2Var.A(2, ml2Var.a());
            lk2Var.A(3, ml2Var.c);
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class b extends ze2 {
        b(t52 t52Var) {
            super(t52Var);
        }

        @Override // defpackage.ze2
        public String e() {
            return "DELETE FROM SystemIdInfo where work_spec_id=? AND generation=?";
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class c extends ze2 {
        c(t52 t52Var) {
            super(t52Var);
        }

        @Override // defpackage.ze2
        public String e() {
            return "DELETE FROM SystemIdInfo where work_spec_id=?";
        }
    }

    public pl2(t52 t52Var) {
        this.a = t52Var;
        this.b = new a(t52Var);
        this.c = new b(t52Var);
        this.d = new c(t52Var);
    }

    public static List h() {
        return Collections.EMPTY_LIST;
    }

    @Override // defpackage.ol2
    public List a() {
        w52 c2 = w52.c("SELECT DISTINCT work_spec_id FROM SystemIdInfo", 0);
        this.a.d();
        Cursor b2 = r90.b(this.a, c2, false, null);
        try {
            ArrayList arrayList = new ArrayList(b2.getCount());
            while (b2.moveToNext()) {
                arrayList.add(b2.getString(0));
            }
            return arrayList;
        } finally {
            b2.close();
            c2.g();
        }
    }

    @Override // defpackage.ol2
    public /* synthetic */ ml2 b(x23 x23Var) {
        return nl2.a(this, x23Var);
    }

    @Override // defpackage.ol2
    public /* synthetic */ void c(x23 x23Var) {
        nl2.b(this, x23Var);
    }

    @Override // defpackage.ol2
    public void d(ml2 ml2Var) {
        this.a.d();
        this.a.e();
        try {
            this.b.j(ml2Var);
            this.a.D();
        } finally {
            this.a.i();
        }
    }

    @Override // defpackage.ol2
    public void e(String str, int i) {
        this.a.d();
        lk2 b2 = this.c.b();
        b2.p(1, str);
        b2.A(2, i);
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

    @Override // defpackage.ol2
    public void f(String str) {
        this.a.d();
        lk2 b2 = this.d.b();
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
            this.d.h(b2);
        }
    }

    @Override // defpackage.ol2
    public ml2 g(String str, int i) {
        w52 c2 = w52.c("SELECT * FROM SystemIdInfo WHERE work_spec_id=? AND generation=?", 2);
        c2.p(1, str);
        c2.A(2, i);
        this.a.d();
        Cursor b2 = r90.b(this.a, c2, false, null);
        try {
            return b2.moveToFirst() ? new ml2(b2.getString(d90.e(b2, "work_spec_id")), b2.getInt(d90.e(b2, "generation")), b2.getInt(d90.e(b2, "system_id"))) : null;
        } finally {
            b2.close();
            c2.g();
        }
    }
}
