package defpackage;

import android.database.Cursor;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class rw1 implements qw1 {
    private final t52 a;
    private final si0 b;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class a extends si0 {
        a(t52 t52Var) {
            super(t52Var);
        }

        @Override // defpackage.ze2
        protected String e() {
            return "INSERT OR REPLACE INTO `Preference` (`key`,`long_value`) VALUES (?,?)";
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // defpackage.si0
        /* renamed from: k, reason: merged with bridge method [inline-methods] */
        public void i(lk2 lk2Var, pw1 pw1Var) {
            lk2Var.p(1, pw1Var.a());
            if (pw1Var.b() == null) {
                lk2Var.O(2);
            } else {
                lk2Var.A(2, pw1Var.b().longValue());
            }
        }
    }

    public rw1(t52 t52Var) {
        this.a = t52Var;
        this.b = new a(t52Var);
    }

    public static List c() {
        return Collections.EMPTY_LIST;
    }

    @Override // defpackage.qw1
    public Long a(String str) {
        w52 c = w52.c("SELECT long_value FROM Preference where `key`=?", 1);
        c.p(1, str);
        this.a.d();
        Long l = null;
        Cursor b = r90.b(this.a, c, false, null);
        try {
            if (b.moveToFirst() && !b.isNull(0)) {
                l = Long.valueOf(b.getLong(0));
            }
            return l;
        } finally {
            b.close();
            c.g();
        }
    }

    @Override // defpackage.qw1
    public void b(pw1 pw1Var) {
        this.a.d();
        this.a.e();
        try {
            this.b.j(pw1Var);
            this.a.D();
        } finally {
            this.a.i();
        }
    }
}
