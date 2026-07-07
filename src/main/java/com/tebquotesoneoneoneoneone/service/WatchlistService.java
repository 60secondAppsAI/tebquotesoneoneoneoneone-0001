package com.tebquotesoneoneoneoneone.service;

import java.util.List;
import java.util.Date;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.tebquotesoneoneoneoneone.domain.Watchlist;
import com.tebquotesoneoneoneoneone.dto.WatchlistDTO;
import com.tebquotesoneoneoneoneone.dto.WatchlistSearchDTO;
import com.tebquotesoneoneoneoneone.dto.WatchlistPageDTO;
import com.tebquotesoneoneoneoneone.dto.WatchlistConvertCriteriaDTO;
import com.tebquotesoneoneoneoneone.service.GenericService;
import com.tebquotesoneoneoneoneone.dto.common.RequestDTO;
import com.tebquotesoneoneoneoneone.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface WatchlistService extends GenericService<Watchlist, Integer> {

	List<Watchlist> findAll();

	ResultDTO addWatchlist(WatchlistDTO watchlistDTO, RequestDTO requestDTO);

	ResultDTO updateWatchlist(WatchlistDTO watchlistDTO, RequestDTO requestDTO);

    Page<Watchlist> getAllWatchlists(Pageable pageable);

    Page<Watchlist> getAllWatchlists(Specification<Watchlist> spec, Pageable pageable);

	ResponseEntity<WatchlistPageDTO> getWatchlists(WatchlistSearchDTO watchlistSearchDTO);
	
	List<WatchlistDTO> convertWatchlistsToWatchlistDTOs(List<Watchlist> watchlists, WatchlistConvertCriteriaDTO convertCriteria);

	WatchlistDTO getWatchlistDTOById(Integer watchlistId);



	
}
