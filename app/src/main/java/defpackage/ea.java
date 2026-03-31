package defpackage;

import android.content.ContentValues;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class ea implements da {
    @Override // defpackage.da
    public void a(fw2 fw2Var) {
        k61.e(fw2Var, "db");
        fw2Var.r("UPDATE workspec SET period_count = 1 WHERE last_enqueue_time <> 0 AND interval_duration <> 0");
        ContentValues contentValues = new ContentValues(1);
        contentValues.put("last_enqueue_time", Long.valueOf(System.currentTimeMillis()));
        fw2Var.M("WorkSpec", 3, contentValues, "last_enqueue_time = 0 AND interval_duration <> 0 ", new Object[0]);
    }

    @Override // defpackage.da
    public /* synthetic */ void b(vg2 vg2Var) {
        ca.a(this, vg2Var);
    }
}
