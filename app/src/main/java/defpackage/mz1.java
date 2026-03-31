package defpackage;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import java.io.File;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class mz1 {
    private final Context a;
    private final h81 b;

    public mz1(Context context, h81 h81Var) {
        this.a = context;
        this.b = h81Var;
    }

    public boolean a(File file) {
        if (file == null) {
            this.b.a("Terminal", "unable to open file");
            return false;
        }
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.addFlags(268435456);
        String name = file.getName();
        try {
            String a = bm1.a(file);
            Uri a2 = g93.a(file, this.a);
            if (a2 != null) {
                intent.putExtra("android.intent.extra.STREAM", a2);
                intent.setType(a);
                intent.setDataAndType(a2, a);
                intent.addFlags(1);
                this.a.startActivity(intent);
                return true;
            }
            this.b.a("Terminal", "unable to download attachment[" + name + "]");
            return false;
        } catch (ActivityNotFoundException unused) {
            this.b.a("Terminal", "no application to view attachment[" + name + "]");
            return false;
        }
    }
}
