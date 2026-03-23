package defpackage;

import android.database.Cursor;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class qc0 implements pc0 {
    private final t52 a;
    private final si0 b;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class a extends si0 {
        a(t52 t52Var) {
            super(t52Var);
        }

        @Override // defpackage.ze2
        protected String e() {
            return "INSERT OR IGNORE INTO `Dependency` (`work_spec_id`,`prerequisite_id`) VALUES (?,?)";
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // defpackage.si0
        /* renamed from: k, reason: merged with bridge method [inline-methods] */
        public void i(lk2 lk2Var, lc0 lc0Var) {
            lk2Var.p(1, lc0Var.b());
            lk2Var.p(2, lc0Var.a());
        }
    }

    public qc0(t52 t52Var) {
        this.a = t52Var;
        this.b = new a(t52Var);
    }

    public static List e() {
        return Collections.EMPTY_LIST;
    }

    @Override // defpackage.pc0
    public List a(String str) {
        w52 c = w52.c("SELECT work_spec_id FROM dependency WHERE prerequisite_id=?", 1);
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

    @Override // defpackage.pc0
    public boolean b(String str) {
        w52 c = w52.c("SELECT COUNT(*)=0 FROM dependency WHERE work_spec_id=? AND prerequisite_id IN (SELECT id FROM workspec WHERE state!=2)", 1);
        c.p(1, str);
        this.a.d();
        boolean z = false;
        Cursor b = r90.b(this.a, c, false, null);
        try {
            if (b.moveToFirst()) {
                z = b.getInt(0) != 0;
            }
            return z;
        } finally {
            b.close();
            c.g();
        }
    }

    @Override // defpackage.pc0
    public void c(lc0 lc0Var) {
        this.a.d();
        this.a.e();
        try {
            this.b.j(lc0Var);
            this.a.D();
        } finally {
            this.a.i();
        }
    }

    @Override // defpackage.pc0
    public boolean d(String str) {
        w52 c = w52.c("SELECT COUNT(*)>0 FROM dependency WHERE prerequisite_id=?", 1);
        c.p(1, str);
        this.a.d();
        boolean z = false;
        Cursor b = r90.b(this.a, c, false, null);
        try {
            if (b.moveToFirst()) {
                z = b.getInt(0) != 0;
            }
            return z;
        } finally {
            b.close();
            c.g();
        }
    }
}
