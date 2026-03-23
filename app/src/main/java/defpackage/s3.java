package defpackage;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import defpackage.j3;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class s3 extends j3 {
    @Override // defpackage.j3
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public Intent a(Context context, Uri uri) {
        v11.e(context, "context");
        v11.e(uri, "input");
        Intent putExtra = new Intent("android.media.action.IMAGE_CAPTURE").putExtra("output", uri);
        v11.d(putExtra, "Intent(MediaStore.ACTION…tore.EXTRA_OUTPUT, input)");
        return putExtra;
    }

    @Override // defpackage.j3
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public final j3.a b(Context context, Uri uri) {
        v11.e(context, "context");
        v11.e(uri, "input");
        return null;
    }

    @Override // defpackage.j3
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public final Boolean c(int i, Intent intent) {
        return Boolean.valueOf(i == -1);
    }
}
