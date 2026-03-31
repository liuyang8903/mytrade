package defpackage;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import defpackage.c3;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class l3 extends c3 {
    @Override // defpackage.c3
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public Intent a(Context context, Uri uri) {
        k61.e(context, "context");
        k61.e(uri, "input");
        Intent putExtra = new Intent("android.media.action.IMAGE_CAPTURE").putExtra("output", uri);
        k61.d(putExtra, "Intent(MediaStore.ACTION…tore.EXTRA_OUTPUT, input)");
        return putExtra;
    }

    @Override // defpackage.c3
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public final c3.a b(Context context, Uri uri) {
        k61.e(context, "context");
        k61.e(uri, "input");
        return null;
    }

    @Override // defpackage.c3
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public final Boolean c(int i, Intent intent) {
        return Boolean.valueOf(i == -1);
    }
}
