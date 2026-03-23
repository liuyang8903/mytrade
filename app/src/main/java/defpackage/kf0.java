package defpackage;

import android.graphics.BitmapFactory;
import android.widget.ImageView;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class kf0 extends wb {
    private void i() {
        if (d()) {
            ImageView imageView = (ImageView) this.b.get();
            imageView.setImageDrawable(new fb(imageView.getContext(), BitmapFactory.decodeResource(imageView.getContext().getResources(), ((Integer) this.a).intValue())));
        }
    }

    @Override // defpackage.wb
    public void a() {
        i();
    }

    @Override // defpackage.wb
    public boolean d() {
        return super.d() && this.a != null;
    }
}
