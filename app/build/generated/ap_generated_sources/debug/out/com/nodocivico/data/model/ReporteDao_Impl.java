package com.nodocivico.data.model;

import android.database.Cursor;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.LiveData;
import androidx.room.EntityDeletionOrUpdateAdapter;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import java.lang.Class;
import java.lang.Exception;
import java.lang.Integer;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Callable;
import javax.annotation.processing.Generated;

@Generated("androidx.room.RoomProcessor")
@SuppressWarnings({"unchecked", "deprecation"})
public final class ReporteDao_Impl implements ReporteDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<Reporte> __insertionAdapterOfReporte;

  private final EntityDeletionOrUpdateAdapter<Reporte> __deletionAdapterOfReporte;

  private final EntityDeletionOrUpdateAdapter<Reporte> __updateAdapterOfReporte;

  public ReporteDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfReporte = new EntityInsertionAdapter<Reporte>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR ABORT INTO `reportes` (`id`,`titulo`,`descripcion`,`categoria`,`prioridad`,`estado`,`ubicacion`,`fecha`,`sincronizado`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement, final Reporte entity) {
        statement.bindLong(1, entity.id);
        if (entity.titulo == null) {
          statement.bindNull(2);
        } else {
          statement.bindString(2, entity.titulo);
        }
        if (entity.descripcion == null) {
          statement.bindNull(3);
        } else {
          statement.bindString(3, entity.descripcion);
        }
        if (entity.categoria == null) {
          statement.bindNull(4);
        } else {
          statement.bindString(4, entity.categoria);
        }
        if (entity.prioridad == null) {
          statement.bindNull(5);
        } else {
          statement.bindString(5, entity.prioridad);
        }
        if (entity.estado == null) {
          statement.bindNull(6);
        } else {
          statement.bindString(6, entity.estado);
        }
        if (entity.ubicacion == null) {
          statement.bindNull(7);
        } else {
          statement.bindString(7, entity.ubicacion);
        }
        if (entity.fecha == null) {
          statement.bindNull(8);
        } else {
          statement.bindString(8, entity.fecha);
        }
        final int _tmp = entity.sincronizado ? 1 : 0;
        statement.bindLong(9, _tmp);
      }
    };
    this.__deletionAdapterOfReporte = new EntityDeletionOrUpdateAdapter<Reporte>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "DELETE FROM `reportes` WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement, final Reporte entity) {
        statement.bindLong(1, entity.id);
      }
    };
    this.__updateAdapterOfReporte = new EntityDeletionOrUpdateAdapter<Reporte>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "UPDATE OR ABORT `reportes` SET `id` = ?,`titulo` = ?,`descripcion` = ?,`categoria` = ?,`prioridad` = ?,`estado` = ?,`ubicacion` = ?,`fecha` = ?,`sincronizado` = ? WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement, final Reporte entity) {
        statement.bindLong(1, entity.id);
        if (entity.titulo == null) {
          statement.bindNull(2);
        } else {
          statement.bindString(2, entity.titulo);
        }
        if (entity.descripcion == null) {
          statement.bindNull(3);
        } else {
          statement.bindString(3, entity.descripcion);
        }
        if (entity.categoria == null) {
          statement.bindNull(4);
        } else {
          statement.bindString(4, entity.categoria);
        }
        if (entity.prioridad == null) {
          statement.bindNull(5);
        } else {
          statement.bindString(5, entity.prioridad);
        }
        if (entity.estado == null) {
          statement.bindNull(6);
        } else {
          statement.bindString(6, entity.estado);
        }
        if (entity.ubicacion == null) {
          statement.bindNull(7);
        } else {
          statement.bindString(7, entity.ubicacion);
        }
        if (entity.fecha == null) {
          statement.bindNull(8);
        } else {
          statement.bindString(8, entity.fecha);
        }
        final int _tmp = entity.sincronizado ? 1 : 0;
        statement.bindLong(9, _tmp);
        statement.bindLong(10, entity.id);
      }
    };
  }

  @Override
  public void insertar(final Reporte reporte) {
    __db.assertNotSuspendingTransaction();
    __db.beginTransaction();
    try {
      __insertionAdapterOfReporte.insert(reporte);
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public void eliminar(final Reporte reporte) {
    __db.assertNotSuspendingTransaction();
    __db.beginTransaction();
    try {
      __deletionAdapterOfReporte.handle(reporte);
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public void actualizar(final Reporte reporte) {
    __db.assertNotSuspendingTransaction();
    __db.beginTransaction();
    try {
      __updateAdapterOfReporte.handle(reporte);
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public LiveData<List<Reporte>> obtenerTodos() {
    final String _sql = "SELECT * FROM reportes ORDER BY id DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return __db.getInvalidationTracker().createLiveData(new String[] {"reportes"}, false, new Callable<List<Reporte>>() {
      @Override
      @Nullable
      public List<Reporte> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfTitulo = CursorUtil.getColumnIndexOrThrow(_cursor, "titulo");
          final int _cursorIndexOfDescripcion = CursorUtil.getColumnIndexOrThrow(_cursor, "descripcion");
          final int _cursorIndexOfCategoria = CursorUtil.getColumnIndexOrThrow(_cursor, "categoria");
          final int _cursorIndexOfPrioridad = CursorUtil.getColumnIndexOrThrow(_cursor, "prioridad");
          final int _cursorIndexOfEstado = CursorUtil.getColumnIndexOrThrow(_cursor, "estado");
          final int _cursorIndexOfUbicacion = CursorUtil.getColumnIndexOrThrow(_cursor, "ubicacion");
          final int _cursorIndexOfFecha = CursorUtil.getColumnIndexOrThrow(_cursor, "fecha");
          final int _cursorIndexOfSincronizado = CursorUtil.getColumnIndexOrThrow(_cursor, "sincronizado");
          final List<Reporte> _result = new ArrayList<Reporte>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final Reporte _item;
            _item = new Reporte();
            _item.id = _cursor.getInt(_cursorIndexOfId);
            if (_cursor.isNull(_cursorIndexOfTitulo)) {
              _item.titulo = null;
            } else {
              _item.titulo = _cursor.getString(_cursorIndexOfTitulo);
            }
            if (_cursor.isNull(_cursorIndexOfDescripcion)) {
              _item.descripcion = null;
            } else {
              _item.descripcion = _cursor.getString(_cursorIndexOfDescripcion);
            }
            if (_cursor.isNull(_cursorIndexOfCategoria)) {
              _item.categoria = null;
            } else {
              _item.categoria = _cursor.getString(_cursorIndexOfCategoria);
            }
            if (_cursor.isNull(_cursorIndexOfPrioridad)) {
              _item.prioridad = null;
            } else {
              _item.prioridad = _cursor.getString(_cursorIndexOfPrioridad);
            }
            if (_cursor.isNull(_cursorIndexOfEstado)) {
              _item.estado = null;
            } else {
              _item.estado = _cursor.getString(_cursorIndexOfEstado);
            }
            if (_cursor.isNull(_cursorIndexOfUbicacion)) {
              _item.ubicacion = null;
            } else {
              _item.ubicacion = _cursor.getString(_cursorIndexOfUbicacion);
            }
            if (_cursor.isNull(_cursorIndexOfFecha)) {
              _item.fecha = null;
            } else {
              _item.fecha = _cursor.getString(_cursorIndexOfFecha);
            }
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfSincronizado);
            _item.sincronizado = _tmp != 0;
            _result.add(_item);
          }
          return _result;
        } finally {
          _cursor.close();
        }
      }

      @Override
      protected void finalize() {
        _statement.release();
      }
    });
  }

  @Override
  public LiveData<Reporte> obtenerPorId(final int id) {
    final String _sql = "SELECT * FROM reportes WHERE id = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, id);
    return __db.getInvalidationTracker().createLiveData(new String[] {"reportes"}, false, new Callable<Reporte>() {
      @Override
      @Nullable
      public Reporte call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfTitulo = CursorUtil.getColumnIndexOrThrow(_cursor, "titulo");
          final int _cursorIndexOfDescripcion = CursorUtil.getColumnIndexOrThrow(_cursor, "descripcion");
          final int _cursorIndexOfCategoria = CursorUtil.getColumnIndexOrThrow(_cursor, "categoria");
          final int _cursorIndexOfPrioridad = CursorUtil.getColumnIndexOrThrow(_cursor, "prioridad");
          final int _cursorIndexOfEstado = CursorUtil.getColumnIndexOrThrow(_cursor, "estado");
          final int _cursorIndexOfUbicacion = CursorUtil.getColumnIndexOrThrow(_cursor, "ubicacion");
          final int _cursorIndexOfFecha = CursorUtil.getColumnIndexOrThrow(_cursor, "fecha");
          final int _cursorIndexOfSincronizado = CursorUtil.getColumnIndexOrThrow(_cursor, "sincronizado");
          final Reporte _result;
          if (_cursor.moveToFirst()) {
            _result = new Reporte();
            _result.id = _cursor.getInt(_cursorIndexOfId);
            if (_cursor.isNull(_cursorIndexOfTitulo)) {
              _result.titulo = null;
            } else {
              _result.titulo = _cursor.getString(_cursorIndexOfTitulo);
            }
            if (_cursor.isNull(_cursorIndexOfDescripcion)) {
              _result.descripcion = null;
            } else {
              _result.descripcion = _cursor.getString(_cursorIndexOfDescripcion);
            }
            if (_cursor.isNull(_cursorIndexOfCategoria)) {
              _result.categoria = null;
            } else {
              _result.categoria = _cursor.getString(_cursorIndexOfCategoria);
            }
            if (_cursor.isNull(_cursorIndexOfPrioridad)) {
              _result.prioridad = null;
            } else {
              _result.prioridad = _cursor.getString(_cursorIndexOfPrioridad);
            }
            if (_cursor.isNull(_cursorIndexOfEstado)) {
              _result.estado = null;
            } else {
              _result.estado = _cursor.getString(_cursorIndexOfEstado);
            }
            if (_cursor.isNull(_cursorIndexOfUbicacion)) {
              _result.ubicacion = null;
            } else {
              _result.ubicacion = _cursor.getString(_cursorIndexOfUbicacion);
            }
            if (_cursor.isNull(_cursorIndexOfFecha)) {
              _result.fecha = null;
            } else {
              _result.fecha = _cursor.getString(_cursorIndexOfFecha);
            }
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfSincronizado);
            _result.sincronizado = _tmp != 0;
          } else {
            _result = null;
          }
          return _result;
        } finally {
          _cursor.close();
        }
      }

      @Override
      protected void finalize() {
        _statement.release();
      }
    });
  }

  @Override
  public LiveData<List<Reporte>> obtenerPendientesSincronizacion() {
    final String _sql = "SELECT * FROM reportes WHERE sincronizado = 0";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return __db.getInvalidationTracker().createLiveData(new String[] {"reportes"}, false, new Callable<List<Reporte>>() {
      @Override
      @Nullable
      public List<Reporte> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfTitulo = CursorUtil.getColumnIndexOrThrow(_cursor, "titulo");
          final int _cursorIndexOfDescripcion = CursorUtil.getColumnIndexOrThrow(_cursor, "descripcion");
          final int _cursorIndexOfCategoria = CursorUtil.getColumnIndexOrThrow(_cursor, "categoria");
          final int _cursorIndexOfPrioridad = CursorUtil.getColumnIndexOrThrow(_cursor, "prioridad");
          final int _cursorIndexOfEstado = CursorUtil.getColumnIndexOrThrow(_cursor, "estado");
          final int _cursorIndexOfUbicacion = CursorUtil.getColumnIndexOrThrow(_cursor, "ubicacion");
          final int _cursorIndexOfFecha = CursorUtil.getColumnIndexOrThrow(_cursor, "fecha");
          final int _cursorIndexOfSincronizado = CursorUtil.getColumnIndexOrThrow(_cursor, "sincronizado");
          final List<Reporte> _result = new ArrayList<Reporte>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final Reporte _item;
            _item = new Reporte();
            _item.id = _cursor.getInt(_cursorIndexOfId);
            if (_cursor.isNull(_cursorIndexOfTitulo)) {
              _item.titulo = null;
            } else {
              _item.titulo = _cursor.getString(_cursorIndexOfTitulo);
            }
            if (_cursor.isNull(_cursorIndexOfDescripcion)) {
              _item.descripcion = null;
            } else {
              _item.descripcion = _cursor.getString(_cursorIndexOfDescripcion);
            }
            if (_cursor.isNull(_cursorIndexOfCategoria)) {
              _item.categoria = null;
            } else {
              _item.categoria = _cursor.getString(_cursorIndexOfCategoria);
            }
            if (_cursor.isNull(_cursorIndexOfPrioridad)) {
              _item.prioridad = null;
            } else {
              _item.prioridad = _cursor.getString(_cursorIndexOfPrioridad);
            }
            if (_cursor.isNull(_cursorIndexOfEstado)) {
              _item.estado = null;
            } else {
              _item.estado = _cursor.getString(_cursorIndexOfEstado);
            }
            if (_cursor.isNull(_cursorIndexOfUbicacion)) {
              _item.ubicacion = null;
            } else {
              _item.ubicacion = _cursor.getString(_cursorIndexOfUbicacion);
            }
            if (_cursor.isNull(_cursorIndexOfFecha)) {
              _item.fecha = null;
            } else {
              _item.fecha = _cursor.getString(_cursorIndexOfFecha);
            }
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfSincronizado);
            _item.sincronizado = _tmp != 0;
            _result.add(_item);
          }
          return _result;
        } finally {
          _cursor.close();
        }
      }

      @Override
      protected void finalize() {
        _statement.release();
      }
    });
  }

  @Override
  public LiveData<Integer> contarTodos() {
    final String _sql = "SELECT COUNT(*) FROM reportes";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return __db.getInvalidationTracker().createLiveData(new String[] {"reportes"}, false, new Callable<Integer>() {
      @Override
      @Nullable
      public Integer call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final Integer _result;
          if (_cursor.moveToFirst()) {
            final Integer _tmp;
            if (_cursor.isNull(0)) {
              _tmp = null;
            } else {
              _tmp = _cursor.getInt(0);
            }
            _result = _tmp;
          } else {
            _result = null;
          }
          return _result;
        } finally {
          _cursor.close();
        }
      }

      @Override
      protected void finalize() {
        _statement.release();
      }
    });
  }

  @Override
  public LiveData<Integer> contarPendientes() {
    final String _sql = "SELECT COUNT(*) FROM reportes WHERE sincronizado = 0";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return __db.getInvalidationTracker().createLiveData(new String[] {"reportes"}, false, new Callable<Integer>() {
      @Override
      @Nullable
      public Integer call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final Integer _result;
          if (_cursor.moveToFirst()) {
            final Integer _tmp;
            if (_cursor.isNull(0)) {
              _tmp = null;
            } else {
              _tmp = _cursor.getInt(0);
            }
            _result = _tmp;
          } else {
            _result = null;
          }
          return _result;
        } finally {
          _cursor.close();
        }
      }

      @Override
      protected void finalize() {
        _statement.release();
      }
    });
  }

  @Override
  public LiveData<Integer> contarSincronizados() {
    final String _sql = "SELECT COUNT(*) FROM reportes WHERE sincronizado = 1";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return __db.getInvalidationTracker().createLiveData(new String[] {"reportes"}, false, new Callable<Integer>() {
      @Override
      @Nullable
      public Integer call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final Integer _result;
          if (_cursor.moveToFirst()) {
            final Integer _tmp;
            if (_cursor.isNull(0)) {
              _tmp = null;
            } else {
              _tmp = _cursor.getInt(0);
            }
            _result = _tmp;
          } else {
            _result = null;
          }
          return _result;
        } finally {
          _cursor.close();
        }
      }

      @Override
      protected void finalize() {
        _statement.release();
      }
    });
  }

  @NonNull
  public static List<Class<?>> getRequiredConverters() {
    return Collections.emptyList();
  }
}
