package ru.kov.coursework.webapp.repository;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import ru.kov.coursework.webapp.httpExceptions.HttpException;
import ru.kov.coursework.webapp.httpExceptions.InternalServerErrorException;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;


public class ItemConnection {

    private static final Logger logger = LogManager.getLogger(ItemConnection.class);

    private final DataBaseConnection dataBaseConnection;

    private static final String INSERT =
            "insert into tbl_items (id, name, price) values (?, ?, ?)";

    private static final String SELECT_ALL =
            "select * from tbl_items";

    private static final String SELECT_MAX_ID =
            "select max(id) from tbl_items";

    private static final String DELETE =
            "delete from tbl_items where id=?";

    private static final String SELECT_BY_ID =
            "select * from tbl_items where id=?";

    private static final String UPDATE =
            "update tbl_items set name=?, price=? where id=?";

    public ItemConnection() {
        this.dataBaseConnection = new DataBaseConnection();
        this.dataBaseConnection.connect();
    }

    public void insertItem(ItemDto itemDto) throws HttpException {
        try (Connection conn = dataBaseConnection.getConnection();
             PreparedStatement psMax = conn.prepareStatement(SELECT_MAX_ID);
             PreparedStatement psInsert = conn.prepareStatement(INSERT);
             ResultSet rs = psMax.executeQuery()) {

            long maxId = rs.next() ? rs.getLong(1) : 0;

            psInsert.setLong(1, maxId + 1);
            psInsert.setString(2, itemDto.getName());
            psInsert.setFloat(3, itemDto.getPrice());

            psInsert.executeUpdate();

        } catch (SQLException e) {
            logger.error(e);
            throw new InternalServerErrorException();
        }
    }

    public List<ItemDto> selectAll() throws HttpException {
        List<ItemDto> list = new ArrayList<>();
        try (Connection conn = dataBaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(SELECT_ALL);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                System.out.println(rs.getLong(1));
                list.add(new ItemDto(
                        rs.getLong(1),
                        rs.getString(2),
                        rs.getFloat(3)
                ));
            }

        } catch (SQLException e) {
            logger.error(e);
            throw new InternalServerErrorException();
        }

        return list;
    }

    public ItemDto selectById(long id) throws HttpException {
        try (Connection conn = dataBaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(SELECT_BY_ID)) {
            ps.setLong(1, id);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new ItemDto(
                            rs.getLong(1),
                            rs.getString(2),
                            rs.getFloat(3)
                    );
                }
            }

        } catch (SQLException e) {
            logger.error(e);
            throw new InternalServerErrorException();
        }

        return null;
    }

    public void delete(long id) throws HttpException {
        try (Connection conn = dataBaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(DELETE)) {

            ps.setLong(1, id);
            ps.executeUpdate();

        } catch (SQLException e) {
            logger.error(e);
            throw new InternalServerErrorException();
        }
    }

    public void update(ItemDto itemDto) throws HttpException {
        try (Connection conn = dataBaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(UPDATE)) {
            ps.setString(1, itemDto.getName());
            ps.setFloat(2, itemDto.getPrice());
            ps.setLong(3, itemDto.getId());
            ps.executeUpdate();
        } catch (SQLException e) {
            logger.error(e);
            throw new InternalServerErrorException();
        }
    }
}