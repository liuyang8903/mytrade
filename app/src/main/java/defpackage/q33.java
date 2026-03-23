package defpackage;

import android.database.Cursor;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class q33 implements p33 {
    private final t52 a;
    private final si0 b;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class a extends si0 {
        a(t52 t52Var) {
            super(t52Var);
        }

        @Override // defpackage.ze2
        protected String e() {
            return "INSERT OR IGNORE INTO `WorkName` (`name`,`work_spec_id`) VALUES (?,?)";
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // defpackage.si0
        /* renamed from: k, reason: merged with bridge method [inline-methods] */
        public void i(lk2 lk2Var, o33 o33Var) {
            lk2Var.p(1, o33Var.a());
            lk2Var.p(2, o33Var.b());
        }
    }

    public q33(t52 t52Var) {
        this.a = t52Var;
        this.b = new a(t52Var);
    }

    public static List c() {
        return Collections.EMPTY_LIST;
    }

    @Override // defpackage.p33
    public void a(o33 o33Var) {
        this.a.d();
        this.a.e();
        try {
            this.b.j(o33Var);
            this.a.D();
        } finally {
            this.a.i();
        }
    }

    @Override // defpackage.p33
    public List b(String str) {
        w52 c = w52.c("SELECT name FROM workname WHERE work_spec_id=?", 1);
        c.p(1, str);
        this.a.d();
        Cursor b = r90.b(this.a, c, false, null);
        try {
            ArrayList arrayList = new ArrayList(b.getCount());
            while (b.moveToNext()) {
                arrayList.add(b.getString(0));
            }
            return arrayList;
        } finally {
            b.close();
            c.g();
        }
    }
}
