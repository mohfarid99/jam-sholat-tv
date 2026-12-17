package id.naufal.jamsholattv;
import android.content.*;import android.database.*;import android.net.Uri;import android.os.*;import android.provider.OpenableColumns;import java.io.*;
public class UpdateFile extends ContentProvider {
 public boolean onCreate(){return true;}
 public String getType(Uri u){return "application/vnd.android.package-archive";}
 public ParcelFileDescriptor openFile(Uri u,String mode)throws FileNotFoundException{if(!"r".equals(mode)||!"/latest.apk".equals(u.getPath()))throw new FileNotFoundException();return ParcelFileDescriptor.open(Updates.file(getContext()),ParcelFileDescriptor.MODE_READ_ONLY);}
 public Cursor query(Uri u,String[] cols,String s,String[] args,String sort){if(!"/latest.apk".equals(u.getPath()))return null;MatrixCursor m=new MatrixCursor(new String[]{OpenableColumns.DISPLAY_NAME,OpenableColumns.SIZE});m.addRow(new Object[]{"JamSholatTV.apk",Updates.file(getContext()).length()});return m;}
 public Uri insert(Uri u,ContentValues v){throw new UnsupportedOperationException();}public int delete(Uri u,String s,String[] a){throw new UnsupportedOperationException();}public int update(Uri u,ContentValues v,String s,String[] a){throw new UnsupportedOperationException();}
}
