package defpackage;

import android.database.Cursor;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Set;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class k43 implements j43 {
    private final t52 a;
    private final si0 b;
    private final ze2 c;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class a extends si0 {
        a(t52 t52Var) {
            super(t52Var);
        }

        @Override // defpackage.ze2
        protected String e() {
            return "INSERT OR IGNORE INTO `WorkTag` (`tag`,`work_spec_id`) VALUES (?,?)";
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // defpackage.si0
        /* renamed from: k, reason: merged with bridge method [inline-methods] */
        public void i(lk2 lk2Var, h43 h43Var) {
            lk2Var.p(1, h43Var.a());
            lk2Var.p(2, h43Var.b());
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class b extends ze2 {
        b(t52 t52Var) {
            super(t52Var);
        }

        @Override // defpackage.ze2
        public String e() {
            return "DELETE FROM worktag WHERE work_spec_id=?";
        }
    }

    public k43(t52 t52Var) {
        this.a = t52Var;
        this.b = new a(t52Var);
        this.c = new b(t52Var);
    }

    public static List d() {
        return Collections.EMPTY_LIST;
    }

    @Override // defpackage.j43
    public void a(h43 h43Var) {
        this.a.d();
        this.a.e();
        try {
            this.b.j(h43Var);
            this.a.D();
        } finally {
            this.a.i();
        }
    }

    @Override // defpackage.j43
    public List b(String str) {
        w52 c = w52.c("SELECT DISTINCT tag FROM worktag WHERE work_spec_id=?", 1);
        c.p(1, str);
        this.a.d();
        Cursor b2 = r90.b(this.a, c, false, null);
        try {
            ArrayList arrayList = new ArrayList(b2.getCount());
            while (b2.moveToNext()) {
                arrayList.add(b2.getString(0));
            }
            return arrayList;
        } finally {
            b2.close();
            c.g();
        }
    }

    @Override // defpackage.j43
    public /* synthetic */ void c(String str, Set set) {
        i43.a(this, str, set);
    }
}
